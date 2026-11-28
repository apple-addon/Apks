package com.apple.android.music.common.audioanalysis;

import Gj.A;
import Gj.v;
import Nj.C1699g;
import Nj.H;
import Nj.K;
import Nj.Y;
import P7.d;
import Uj.C2505d;
import Xj.b;
import Xj.c;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.download.g;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.offline.DownloadRequest;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p202ja.J;
import p379s8.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/common/audioanalysis/AudioAnalysisSanitizerWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioAnalysisSanitizerWorker extends Worker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2505d f41345a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioAnalysisSanitizerWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        l.g(context, "context");
        l.g(workerParameters, "workerParameters");
        c cVar = Y.f13596a;
        this.f41345a = H.a(b.f26480b);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c9 A[Catch: Exception -> 0x009d, TRY_LEAVE, TryCatch #0 {Exception -> 0x009d, blocks: (B:26:0x005d, B:28:0x0063, B:30:0x006f, B:32:0x0075, B:34:0x0079, B:36:0x007d, B:38:0x0083, B:40:0x0092, B:43:0x009f, B:50:0x00c5, B:51:0x00c9, B:44:0x00a2, B:46:0x00ad), top: B:56:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00c9, please report this as an issue */
    public static final Serializable g(AudioAnalysisSanitizerWorker audioAnalysisSanitizerWorker, p150gi.c cVar) {
        d dVar;
        File[] fileArrListFiles;
        String strSubstring;
        Integer numQ;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f15320c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f15320c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(audioAnalysisSanitizerWorker, cVar);
            }
        } else {
            dVar = new d(audioAnalysisSanitizerWorker, cVar);
        }
        Object objH = dVar.f15318a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = dVar.f15320c;
        if (i11 == 0) {
            r.b(objH);
            dVar.f15320c = 1;
            objH = audioAnalysisSanitizerWorker.h(dVar);
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objH);
        }
        File file = (File) objH;
        ArrayList arrayList = new ArrayList();
        if (file != null && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                try {
                    if (file2.isDirectory() && l.c(file2.getName(), DownloadRequest.TYPE_HLS)) {
                        File[] fileArrListFiles2 = file2.listFiles();
                        if (fileArrListFiles2 != null) {
                            for (File file3 : fileArrListFiles2) {
                                if (file3 != null && file3.isDirectory()) {
                                    String name2 = file3.getName();
                                    l.f(name2, "getName(...)");
                                    if (TextUtils.isDigitsOnly(name2)) {
                                        file3.getName();
                                        arrayList.add(file3.getName());
                                    }
                                }
                            }
                        }
                    } else {
                        l.d(name);
                        if (A.O(name, "_", 0, false, 6) != -1) {
                            strSubstring = name.substring(0, A.O(name, "_", 0, false, 6));
                            l.f(strSubstring, "substring(...)");
                            numQ = v.q(strSubstring);
                        }
                        if (numQ != null || strSubstring == null) {
                            K.c(Log.d("AudioAnalysisSanitizer", "This file is not an asset " + strSubstring));
                        } else {
                            arrayList.add(strSubstring);
                        }
                    }
                    strSubstring = null;
                    numQ = null;
                    if (numQ != null) {
                        K.c(Log.d("AudioAnalysisSanitizer", "This file is not an asset " + strSubstring));
                    } else {
                        K.c(Log.d("AudioAnalysisSanitizer", "This file is not an asset " + strSubstring));
                    }
                } catch (Exception e10) {
                    e10.toString();
                }
            }
        }
        return arrayList;
    }

    @Override // androidx.work.Worker
    public final androidx.work.c.a doWork() {
        C1699g.c(this.f41345a, null, null, new P7.b(this, null), 3);
        return new androidx.work.c.a.C0409c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(p150gi.c cVar) {
        P7.c cVar2;
        if (cVar instanceof P7.c) {
            cVar2 = (P7.c) cVar;
            int i10 = cVar2.f15317c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f15317c = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new P7.c(this, cVar);
            }
        } else {
            cVar2 = new P7.c(this, cVar);
        }
        Object objB = cVar2.f15315a;
        Object obj = a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f15317c;
        if (i11 == 0) {
            r.b(objB);
            J j10 = J.f60481a;
            cVar2.f15317c = 1;
            objB = j10.b(cVar2);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objB);
        }
        try {
            if (((g) objB) == g.SDCARD) {
                return j.e();
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return new File(AppleMusicApplication.a.a().getNoBackupFilesDir(), GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS);
        } catch (IOException unused) {
            return null;
        }
    }
}
