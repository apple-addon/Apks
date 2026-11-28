package com.apple.android.music.settings.services;

import android.app.IntentService;
import android.content.Intent;
import android.os.Process;
import android.os.StatFs;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.download.C12348a;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.util.HlsDownloadInfo;
import com.apple.android.music.playback.util.SubscriptionAssetFileProcessor;
import com.apple.android.music.settings.events.MediaTransferProgressEvent;
import com.apple.android.music.settings.events.MediaTransferStatusEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.ClosedByInterruptException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.C19981l;
import p108F.C1201b;
import p118F9.C1358d;
import p195J3.C2493d;
import p263Ma.C3677b;
import p280N6.C3918f;
import p280N6.InterfaceC3919g;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19375F;
import p753lh.C20390b;
import p870s8.C23128j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class MediaTransferService extends IntentService {

    /* JADX INFO: renamed from: e */
    public static EnumC12368g f50587e;

    /* JADX INFO: renamed from: f */
    public static EnumC14813b f50588f = EnumC14813b.NO_TRANSFER;

    /* JADX INFO: renamed from: a */
    public long f50589a;

    /* JADX INFO: renamed from: b */
    public final C20390b f50590b;

    /* JADX INFO: renamed from: c */
    public final C1201b f50591c;

    /* JADX INFO: renamed from: d */
    public int f50592d;

    /* JADX INFO: renamed from: com.apple.android.music.settings.services.MediaTransferService$a */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC14812a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final EnumC12368g f50593a;

        public RunnableC14812a(EnumC12368g enumC12368g, EnumC12368g enumC12368g2) {
            this.f50593a = enumC12368g2;
        }

        /* JADX INFO: renamed from: b */
        public static void m18980b(File file, File file2) throws Throwable {
            FileOutputStream fileOutputStream;
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bArr = new byte[1048576];
                        while (true) {
                            int i10 = fileInputStream2.read(bArr);
                            if (i10 <= 0) {
                                fileInputStream2.close();
                                fileOutputStream.close();
                                return;
                            }
                            fileOutputStream.write(bArr, 0, i10);
                        }
                    } catch (FileNotFoundException e10) {
                        e = e10;
                        fileInputStream = fileInputStream2;
                        try {
                            EnumC12368g enumC12368g = MediaTransferService.f50587e;
                            e.getMessage();
                            fileInputStream.close();
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream.close();
                            fileOutputStream.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileInputStream = fileInputStream2;
                        fileInputStream.close();
                        fileOutputStream.close();
                        throw th;
                    }
                } catch (FileNotFoundException e11) {
                    e = e11;
                    fileOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                }
            } catch (FileNotFoundException e12) {
                e = e12;
                fileOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
            }
        }

        /* JADX INFO: renamed from: a */
        public final boolean m18981a(File file, File file2, AtomicLong atomicLong, AtomicInteger atomicInteger) throws Throwable {
            AtomicLong atomicLong2;
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                EnumC12368g enumC12368g = MediaTransferService.f50587e;
                MediaTransferService mediaTransferService = MediaTransferService.this;
                for (File file3 : fileArrListFiles) {
                    if (Thread.interrupted()) {
                        mediaTransferService.f50590b.m26867f(new MediaTransferStatusEvent(true, MediaTransferStatusEvent.EnumC14773a.CANCELLED));
                        return false;
                    }
                    try {
                        try {
                            File file4 = new File(file2, file3.getName());
                            if (file3.isDirectory() || !file4.createNewFile()) {
                                atomicLong2 = atomicLong;
                            } else {
                                FileChannel channel = new FileInputStream(file3).getChannel();
                                FileChannel channel2 = new FileOutputStream(file4).getChannel();
                                if (channel.size() >= 102400000) {
                                    m18980b(file3, file4);
                                } else {
                                    channel.transferTo(0L, channel.size(), channel2);
                                }
                                atomicLong2 = atomicLong;
                                try {
                                    atomicLong2.set(atomicLong.get() + file4.length());
                                    if (HlsDownloadInfo.downloadInfoFileName.equals(file4.getName())) {
                                        HlsDownloadInfo.Companion companion = HlsDownloadInfo.INSTANCE;
                                        HlsDownloadInfo hlsDownloadInfoDeserializing = companion.deserializing(file2);
                                        companion.serializing(file2, new HlsDownloadInfo(file2.getPath(), hlsDownloadInfoDeserializing.getMasterManifest(), hlsDownloadInfoDeserializing.getPlaylistManifest(), hlsDownloadInfoDeserializing.getAssetFilename(), hlsDownloadInfoDeserializing.getVariantIndex(), hlsDownloadInfoDeserializing.getAssetSize()));
                                    }
                                } catch (FileNotFoundException e10) {
                                    e = e10;
                                    EnumC12368g enumC12368g2 = MediaTransferService.f50587e;
                                    e.toString();
                                    mediaTransferService.f50591c.add(file3.getName());
                                } catch (IOException e11) {
                                    e = e11;
                                    EnumC12368g enumC12368g3 = MediaTransferService.f50587e;
                                    e.toString();
                                    mediaTransferService.f50591c.add(file3.getName());
                                }
                            }
                        } catch (ClosedByInterruptException e12) {
                            EnumC12368g enumC12368g4 = MediaTransferService.f50587e;
                            e12.toString();
                            mediaTransferService.f50590b.m26867f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.EnumC14773a.CANCELLED));
                            return false;
                        }
                    } catch (FileNotFoundException e13) {
                        e = e13;
                        atomicLong2 = atomicLong;
                    } catch (IOException e14) {
                        e = e14;
                        atomicLong2 = atomicLong;
                    }
                    if (file3.getName().endsWith(".mp4") || file3.getName().endsWith(MediaAssetInfo.FILE_EXTENSION)) {
                        C20390b c20390b = mediaTransferService.f50590b;
                        atomicLong2.get();
                        file3.getName();
                        int i10 = atomicInteger.get();
                        int i11 = mediaTransferService.f50592d;
                        MediaTransferProgressEvent mediaTransferProgressEvent = new MediaTransferProgressEvent();
                        mediaTransferProgressEvent.f50487a = i10;
                        mediaTransferProgressEvent.f50489c = i11;
                        mediaTransferProgressEvent.f50488b = this.f50593a;
                        c20390b.m26867f(mediaTransferProgressEvent);
                        atomicInteger.incrementAndGet();
                    }
                }
            }
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:106:0x0209  */
        /* JADX WARN: Code duplicated, block: B:108:0x020d  */
        /* JADX WARN: Code duplicated, block: B:112:0x021d A[Catch: IOException -> 0x0243, TRY_LEAVE, TryCatch #1 {IOException -> 0x0243, blocks: (B:110:0x0217, B:112:0x021d), top: B:149:0x0217 }] */
        /* JADX WARN: Code duplicated, block: B:118:0x0250  */
        /* JADX WARN: Code duplicated, block: B:119:0x0253  */
        /* JADX WARN: Code duplicated, block: B:123:0x0290  */
        /* JADX WARN: Code duplicated, block: B:125:0x02b9  */
        /* JADX WARN: Code duplicated, block: B:127:0x02c6  */
        /* JADX WARN: Code duplicated, block: B:129:0x02ca  */
        /* JADX WARN: Code duplicated, block: B:131:0x02d0  */
        /* JADX WARN: Code duplicated, block: B:132:0x02d7  */
        /* JADX WARN: Code duplicated, block: B:133:0x02de  */
        /* JADX WARN: Code duplicated, block: B:136:0x02e6  */
        /* JADX WARN: Code duplicated, block: B:139:0x02f5  */
        /* JADX WARN: Code duplicated, block: B:149:0x0217 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:112:0x021d, please report this as an issue */
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            boolean zM18981a;
            boolean z10;
            EnumC14813b enumC14813b;
            File fileM16286b;
            C3677b.b bVar;
            boolean zBooleanValue;
            C1201b c1201b;
            C3918f.a aVar;
            MediaLibrary mediaLibraryM15114d0;
            MediaTransferStatusEvent.EnumC14773a enumC14773a;
            boolean z11 = true;
            MediaTransferService mediaTransferService = MediaTransferService.this;
            Process.setThreadPriority(10);
            try {
                EnumC12368g enumC12368g = EnumC12368g.SDCARD;
                EnumC12368g enumC12368g2 = MediaTransferService.f50587e;
                File fileM29424e = C23128j.m29424e();
                EnumC12368g enumC12368g3 = EnumC12368g.APPSPACE;
                File fileM29424e2 = enumC12368g3 == enumC12368g ? C23128j.m29424e() : new File(mediaTransferService.getApplicationContext().getNoBackupFilesDir(), GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS);
                if (fileM29424e == null) {
                    mediaTransferService.f50590b.m26867f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.EnumC14773a.FAIL_FILE_NOT_FOUND));
                    return;
                }
                if (fileM29424e2 == null) {
                    mediaTransferService.f50590b.m26867f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.EnumC14773a.FAIL_FILE_NOT_FOUND));
                    return;
                }
                if (!fileM29424e.exists()) {
                    mediaTransferService.f50590b.m26867f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.EnumC14773a.FAIL_IOEXCEPTION));
                    return;
                }
                File fileM16286b2 = C12348a.m16286b(mediaTransferService.getApplicationContext());
                if (fileM16286b2 == null || !fileM16286b2.exists()) {
                    mediaTransferService.f50590b.m26867f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.EnumC14773a.FAIL_IOEXCEPTION));
                    return;
                }
                EnumC12368g storageLocation = this.f50593a;
                if (storageLocation != enumC12368g) {
                    if (storageLocation != enumC12368g3) {
                        mediaTransferService.f50590b.m26867f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.EnumC14773a.FAIL_WRONGFOLDER));
                        return;
                    }
                    fileM29424e = fileM29424e2;
                }
                EnumC14813b enumC14813b2 = EnumC14813b.ONGOING;
                if (enumC14813b2 == EnumC14813b.PAUSED) {
                    throw new RuntimeException("Illegal progress state for media transfer - ProgressState.PAUSED ");
                }
                MediaTransferService.f50588f = enumC14813b2;
                try {
                    for (File file : MediaTransferService.m18979b(fileM16286b2)) {
                        File file2 = fileM16286b2.exists() ? new File(fileM16286b2, file.getName().replace("sinf1", "sinf2")) : null;
                        FileInputStream fileInputStream = new FileInputStream(file);
                        byte[] bArr = new byte[(int) file.length()];
                        fileInputStream.read(bArr);
                        fileInputStream.close();
                        FileInputStream fileInputStream2 = new FileInputStream(file2);
                        byte[] bArr2 = new byte[(int) file2.length()];
                        fileInputStream2.read(bArr2);
                        fileInputStream2.close();
                        new SubscriptionAssetFileProcessor(fileM16286b2.exists() ? new File(fileM16286b2, file.getName().split(".sinf1")[0]) : null).processAsset(Collections.singletonMap(1, bArr), Collections.singletonMap(1, bArr2));
                        file.delete();
                        file2.delete();
                    }
                } catch (FileNotFoundException e10) {
                    e10.printStackTrace();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
                mediaTransferService.f50589a = MediaTransferService.m18978a(fileM16286b2);
                boolean zMkdir = !fileM29424e.exists() ? fileM29424e.mkdir() : true;
                if (fileM29424e.exists()) {
                    File file3 = new File(fileM29424e, ".nomedia");
                    if (!file3.exists()) {
                        try {
                            file3.createNewFile();
                        } catch (IOException e12) {
                            EnumC12368g enumC12368g4 = MediaTransferService.f50587e;
                            e12.toString();
                        }
                    }
                }
                if (!zMkdir) {
                    EnumC12368g enumC12368g5 = MediaTransferService.f50587e;
                }
                if (mediaTransferService.f50589a <= new StatFs(fileM29424e.getAbsolutePath()).getAvailableBytes()) {
                    mediaTransferService.f50592d = C23128j.m29425f(fileM16286b2);
                    AtomicInteger atomicInteger = new AtomicInteger(1);
                    AtomicLong atomicLong = new AtomicLong();
                    zM18981a = m18981a(fileM16286b2, fileM29424e, atomicLong, atomicInteger);
                    if (zM18981a) {
                        File file4 = new File(fileM16286b2, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase());
                        if (file4.exists()) {
                            File[] fileArrListFiles = file4.listFiles();
                            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                                z10 = true;
                                zM18981a = true;
                            } else {
                                File file5 = new File(fileM29424e, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase());
                                if (file5.exists() ? file5.isDirectory() : file5.mkdir()) {
                                    int length = fileArrListFiles.length;
                                    boolean zM18981a2 = true;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < length) {
                                            File file6 = fileArrListFiles[i10];
                                            if (file6.isDirectory()) {
                                                z10 = z11;
                                                File file7 = new File(file5, file6.getName());
                                                if (file7.exists() || file7.mkdir()) {
                                                    zM18981a2 = m18981a(file6, file7, atomicLong, atomicInteger);
                                                    if (!zM18981a2) {
                                                    }
                                                }
                                            } else {
                                                z10 = z11;
                                            }
                                            i10++;
                                            z11 = z10;
                                        } else {
                                            z10 = z11;
                                        }
                                        zM18981a = zM18981a2;
                                    }
                                }
                                zM18981a = false;
                            }
                        } else {
                            zM18981a = true;
                            z10 = true;
                        }
                    } else {
                        z10 = true;
                    }
                    enumC14813b = EnumC14813b.COMPLETE;
                    if (enumC14813b != EnumC14813b.PAUSED) {
                        throw new RuntimeException("Illegal progress state for media transfer - ProgressState.PAUSED ");
                    }
                    MediaTransferService.f50588f = enumC14813b;
                    if (zM18981a) {
                        fileM16286b = C12348a.m16286b(mediaTransferService.getApplicationContext());
                        if (fileM16286b != null) {
                            try {
                                if (fileM16286b.exists()) {
                                    fileM16286b.getAbsolutePath();
                                    File file8 = new File(fileM16286b.getAbsolutePath() + System.currentTimeMillis());
                                    fileM16286b.renameTo(file8);
                                    C23128j.m29422c(file8);
                                }
                            } catch (IOException e13) {
                                EnumC12368g enumC12368g6 = MediaTransferService.f50587e;
                                fileM16286b.getAbsolutePath();
                                e13.toString();
                            }
                        }
                        if (storageLocation == EnumC12368g.APPSPACE) {
                            bVar = C3677b.b.DOWNLOAD_LOCATION_INTERNAL_STORAGE;
                        } else {
                            bVar = C3677b.b.DOWNLOAD_LOCATION_SD_CARD;
                        }
                        String location = bVar.toString();
                        C19981l.m26525g(location, "location");
                        C19981l.m26525g(storageLocation, "storageLocation");
                        C7858c c7858c = C4087Y.f13770a;
                        zBooleanValue = ((Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new C19375F(location, storageLocation, null))).booleanValue();
                        mediaTransferService.getApplicationContext();
                        fileM29424e.getAbsolutePath();
                        c1201b = mediaTransferService.f50591c;
                        aVar = new C3918f.a();
                        aVar.f13344c = InterfaceC3919g.a.Downloaded;
                        aVar.f13347f = false;
                        mediaLibraryM15114d0 = C10503a.m15114d0();
                        if (mediaLibraryM15114d0 != null) {
                            ((C10503a) mediaLibraryM15114d0).mo15084g(new C3918f(aVar)).m32292f(new C2493d(c1201b, mediaLibraryM15114d0)).m32295j(new C1358d(2), new C11497D0().m15767a());
                        }
                        if (!zBooleanValue) {
                            mediaTransferService.f50590b.m26867f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.EnumC14773a.FAIL_IOEXCEPTION));
                            return;
                        }
                        if (mediaTransferService.f50592d == 0) {
                            enumC14773a = MediaTransferStatusEvent.EnumC14773a.SUCCESS_NO_CONTENT;
                            if (bVar == C3677b.b.DOWNLOAD_LOCATION_INTERNAL_STORAGE) {
                                enumC14773a.m18962g(R.string.mediatransfer_success_title_storage_location_changed_device_storage);
                            } else {
                                enumC14773a.m18962g(R.string.mediatransfer_success_title_storage_location_changed_sd_card);
                            }
                        } else {
                            enumC14773a = MediaTransferStatusEvent.EnumC14773a.SUCCESS;
                        }
                        if (mediaTransferService.f50591c.f3596c > 0) {
                            enumC14773a = MediaTransferStatusEvent.EnumC14773a.PARTIAL_SUCCESS;
                        }
                        mediaTransferService.f50590b.m26867f(new MediaTransferStatusEvent(z10, enumC14773a));
                    }
                }
                EnumC12368g enumC12368g7 = MediaTransferService.f50587e;
                mediaTransferService.f50590b.m26867f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.EnumC14773a.FAIL_NO_SPACE));
                z10 = true;
                zM18981a = false;
                enumC14813b = EnumC14813b.COMPLETE;
                if (enumC14813b != EnumC14813b.PAUSED) {
                    throw new RuntimeException("Illegal progress state for media transfer - ProgressState.PAUSED ");
                }
                MediaTransferService.f50588f = enumC14813b;
                if (zM18981a) {
                    fileM16286b = C12348a.m16286b(mediaTransferService.getApplicationContext());
                    if (fileM16286b != null) {
                        if (fileM16286b.exists()) {
                            fileM16286b.getAbsolutePath();
                            File file9 = new File(fileM16286b.getAbsolutePath() + System.currentTimeMillis());
                            fileM16286b.renameTo(file9);
                            C23128j.m29422c(file9);
                        }
                    }
                    if (storageLocation == EnumC12368g.APPSPACE) {
                        bVar = C3677b.b.DOWNLOAD_LOCATION_INTERNAL_STORAGE;
                    } else {
                        bVar = C3677b.b.DOWNLOAD_LOCATION_SD_CARD;
                    }
                    String location2 = bVar.toString();
                    C19981l.m26525g(location2, "location");
                    C19981l.m26525g(storageLocation, "storageLocation");
                    C7858c c7858c2 = C4087Y.f13770a;
                    zBooleanValue = ((Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new C19375F(location2, storageLocation, null))).booleanValue();
                    mediaTransferService.getApplicationContext();
                    fileM29424e.getAbsolutePath();
                    c1201b = mediaTransferService.f50591c;
                    aVar = new C3918f.a();
                    aVar.f13344c = InterfaceC3919g.a.Downloaded;
                    aVar.f13347f = false;
                    mediaLibraryM15114d0 = C10503a.m15114d0();
                    if (mediaLibraryM15114d0 != null) {
                        ((C10503a) mediaLibraryM15114d0).mo15084g(new C3918f(aVar)).m32292f(new C2493d(c1201b, mediaLibraryM15114d0)).m32295j(new C1358d(2), new C11497D0().m15767a());
                    }
                    if (!zBooleanValue) {
                        mediaTransferService.f50590b.m26867f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.EnumC14773a.FAIL_IOEXCEPTION));
                        return;
                    }
                    if (mediaTransferService.f50592d == 0) {
                        enumC14773a = MediaTransferStatusEvent.EnumC14773a.SUCCESS_NO_CONTENT;
                        if (bVar == C3677b.b.DOWNLOAD_LOCATION_INTERNAL_STORAGE) {
                            enumC14773a.m18962g(R.string.mediatransfer_success_title_storage_location_changed_device_storage);
                        } else {
                            enumC14773a.m18962g(R.string.mediatransfer_success_title_storage_location_changed_sd_card);
                        }
                    } else {
                        enumC14773a = MediaTransferStatusEvent.EnumC14773a.SUCCESS;
                    }
                    if (mediaTransferService.f50591c.f3596c > 0) {
                        enumC14773a = MediaTransferStatusEvent.EnumC14773a.PARTIAL_SUCCESS;
                    }
                    mediaTransferService.f50590b.m26867f(new MediaTransferStatusEvent(z10, enumC14773a));
                }
            } catch (IOException unused) {
                mediaTransferService.f50590b.m26867f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.EnumC14773a.FAIL_FILE_NOT_FOUND));
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.settings.services.MediaTransferService$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC14813b {
        private static final /* synthetic */ EnumC14813b[] $VALUES;
        public static final EnumC14813b COMPLETE;
        public static final EnumC14813b ERROR;
        public static final EnumC14813b FORCED_PAUSE;
        public static final EnumC14813b NO_TRANSFER;
        public static final EnumC14813b ONGOING;
        public static final EnumC14813b PAUSED;

        static {
            EnumC14813b enumC14813b = new EnumC14813b("NO_TRANSFER", 0);
            NO_TRANSFER = enumC14813b;
            EnumC14813b enumC14813b2 = new EnumC14813b("ONGOING", 1);
            ONGOING = enumC14813b2;
            EnumC14813b enumC14813b3 = new EnumC14813b("PAUSED", 2);
            PAUSED = enumC14813b3;
            EnumC14813b enumC14813b4 = new EnumC14813b("FORCED_PAUSE", 3);
            FORCED_PAUSE = enumC14813b4;
            EnumC14813b enumC14813b5 = new EnumC14813b("COMPLETE", 4);
            COMPLETE = enumC14813b5;
            EnumC14813b enumC14813b6 = new EnumC14813b("ERROR", 5);
            ERROR = enumC14813b6;
            $VALUES = new EnumC14813b[]{enumC14813b, enumC14813b2, enumC14813b3, enumC14813b4, enumC14813b5, enumC14813b6};
        }

        public EnumC14813b() {
            throw null;
        }

        public static EnumC14813b valueOf(String str) {
            return (EnumC14813b) Enum.valueOf(EnumC14813b.class, str);
        }

        public static EnumC14813b[] values() {
            return (EnumC14813b[]) $VALUES.clone();
        }
    }

    public MediaTransferService() {
        super("MediaTransferService");
        this.f50589a = 0L;
        this.f50590b = C20390b.m26863b();
        this.f50591c = new C1201b(null);
    }

    /* JADX INFO: renamed from: a */
    public static long m18978a(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        long jM18978a = 0;
        for (File file2 : file.listFiles()) {
            jM18978a += m18978a(file2);
        }
        return jM18978a;
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m18979b(File file) {
        ArrayList arrayList = new ArrayList();
        if (file.exists()) {
            for (File file2 : file.listFiles()) {
                if (file2.getName().endsWith(".sinf1")) {
                    arrayList.add(file2);
                }
            }
        }
        return arrayList;
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) throws Throwable {
        String stringExtra = intent.getStringExtra("media_transfer_event");
        if (!"value_start_transfer".equals(stringExtra)) {
            if ("value_cancel_transfer".equals(stringExtra) && f50588f == EnumC14813b.ONGOING) {
                throw null;
            }
            return;
        }
        EnumC12368g enumC12368gValueOf = EnumC12368g.valueOf(intent.getStringExtra("destinationLocation"));
        EnumC12368g enumC12368g = EnumC12368g.APPSPACE;
        if (enumC12368gValueOf == enumC12368g) {
            enumC12368g = EnumC12368g.SDCARD;
        }
        this.f50591c.clear();
        f50587e = enumC12368gValueOf;
        new RunnableC14812a(enumC12368g, enumC12368gValueOf).run();
    }
}
