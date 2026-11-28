package com.apple.android.music.common.audioanalysis;

import ai.C8541r;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.AbstractC9554c;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.offline.DownloadRequest;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1731v;
import p292Nj.C4054H;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p322P7.C4585b;
import p322P7.C4586c;
import p322P7.C4587d;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19383J;
import p870s8.C23128j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/common/audioanalysis/AudioAnalysisSanitizerWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AudioAnalysisSanitizerWorker extends Worker {

    /* JADX INFO: renamed from: a */
    public final C6877d f42537a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioAnalysisSanitizerWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(workerParameters, "workerParameters");
        C7858c c7858c = C4087Y.f13770a;
        this.f42537a = C4054H.m6142a(ExecutorC7857b.f26834b);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c9 A[Catch: Exception -> 0x009d, TRY_LEAVE, TryCatch #0 {Exception -> 0x009d, blocks: (B:26:0x005d, B:28:0x0063, B:30:0x006f, B:32:0x0075, B:34:0x0079, B:36:0x007d, B:38:0x0083, B:40:0x0092, B:43:0x009f, B:50:0x00c5, B:51:0x00c9, B:44:0x00a2, B:46:0x00ad), top: B:56:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00c9, please report this as an issue */
    /* JADX INFO: renamed from: g */
    public static final Serializable m16005g(AudioAnalysisSanitizerWorker audioAnalysisSanitizerWorker, AbstractC18775c abstractC18775c) {
        C4587d c4587d;
        File[] fileArrListFiles;
        String strSubstring;
        Integer numM2967q;
        if (abstractC18775c instanceof C4587d) {
            c4587d = (C4587d) abstractC18775c;
            int i10 = c4587d.f15509c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4587d.f15509c = i10 - Integer.MIN_VALUE;
            } else {
                c4587d = new C4587d(audioAnalysisSanitizerWorker, abstractC18775c);
            }
        } else {
            c4587d = new C4587d(audioAnalysisSanitizerWorker, abstractC18775c);
        }
        Object objM16006h = c4587d.f15507a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4587d.f15509c;
        if (i11 == 0) {
            C8541r.m11034b(objM16006h);
            c4587d.f15509c = 1;
            objM16006h = audioAnalysisSanitizerWorker.m16006h(c4587d);
            if (objM16006h == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM16006h);
        }
        File file = (File) objM16006h;
        ArrayList arrayList = new ArrayList();
        if (file != null && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                try {
                    if (file2.isDirectory() && C19981l.m26521c(file2.getName(), DownloadRequest.TYPE_HLS)) {
                        File[] fileArrListFiles2 = file2.listFiles();
                        if (fileArrListFiles2 != null) {
                            for (File file3 : fileArrListFiles2) {
                                if (file3 != null && file3.isDirectory()) {
                                    String name2 = file3.getName();
                                    C19981l.m26524f(name2, "getName(...)");
                                    if (TextUtils.isDigitsOnly(name2)) {
                                        file3.getName();
                                        arrayList.add(file3.getName());
                                    }
                                }
                            }
                        }
                    } else {
                        C19981l.m26522d(name);
                        if (C1708A.m2858O(name, "_", 0, false, 6) != -1) {
                            strSubstring = name.substring(0, C1708A.m2858O(name, "_", 0, false, 6));
                            C19981l.m26524f(strSubstring, "substring(...)");
                            numM2967q = C1731v.m2967q(strSubstring);
                        }
                        if (numM2967q != null || strSubstring == null) {
                            C4060K.m6151c(Log.d("AudioAnalysisSanitizer", "This file is not an asset " + strSubstring));
                        } else {
                            arrayList.add(strSubstring);
                        }
                    }
                    strSubstring = null;
                    numM2967q = null;
                    if (numM2967q != null) {
                        C4060K.m6151c(Log.d("AudioAnalysisSanitizer", "This file is not an asset " + strSubstring));
                    } else {
                        C4060K.m6151c(Log.d("AudioAnalysisSanitizer", "This file is not an asset " + strSubstring));
                    }
                } catch (Exception e10) {
                    e10.toString();
                }
            }
        }
        return arrayList;
    }

    @Override // androidx.work.Worker
    public final AbstractC9554c.a doWork() {
        C4101g.m6221c(this.f42537a, null, null, new C4585b(this, null), 3);
        return new AbstractC9554c.a.c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m16006h(AbstractC18775c abstractC18775c) {
        C4586c c4586c;
        if (abstractC18775c instanceof C4586c) {
            c4586c = (C4586c) abstractC18775c;
            int i10 = c4586c.f15506c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4586c.f15506c = i10 - Integer.MIN_VALUE;
            } else {
                c4586c = new C4586c(this, abstractC18775c);
            }
        } else {
            c4586c = new C4586c(this, abstractC18775c);
        }
        Object objM25695b = c4586c.f15504a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4586c.f15506c;
        if (i11 == 0) {
            C8541r.m11034b(objM25695b);
            C19383J c19383j = C19383J.f62054a;
            c4586c.f15506c = 1;
            objM25695b = c19383j.m25695b(c4586c);
            if (objM25695b == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM25695b);
        }
        try {
            if (((EnumC12368g) objM25695b) == EnumC12368g.SDCARD) {
                return C23128j.m29424e();
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            return new File(AppleMusicApplication.C10541a.m15193a().getNoBackupFilesDir(), GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS);
        } catch (IOException unused) {
            return null;
        }
    }
}
