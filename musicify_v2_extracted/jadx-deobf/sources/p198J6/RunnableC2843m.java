package p198J6;

import android.media.AudioTrack;
import android.os.Handler;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.music.model.BasePlaybackItem;
import java.util.concurrent.ScheduledExecutorService;
import p006A6.C0076b;
import p047C3.C0549w;
import p050C6.C0563a;
import p195J3.C2444A;
import p216K3.C3199x;
import p259M6.C3651d;

/* JADX INFO: renamed from: J6.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2843m implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9317a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9318b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9319c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f9320d;

    public /* synthetic */ RunnableC2843m(Object obj, Object obj2, Object obj3, int i10) {
        this.f9317a = i10;
        this.f9318b = obj;
        this.f9319c = obj2;
        this.f9320d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0128  */
    /* JADX WARN: Code duplicated, block: B:75:0x0134 A[LOOP:0: B:52:0x00e9->B:75:0x0134, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x0138 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        BasePlaybackItem basePlaybackItemM1109g;
        switch (this.f9317a) {
            case 0:
                System.currentTimeMillis();
                C2847q c2847q = (C2847q) this.f9318b;
                if (c2847q.f9337g.get() == null) {
                    C2847q.m4692d("addEntity 1");
                }
                SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = c2847q.f9337g;
                sVPlaylistSessionSRef.get().addEntity(((C3651d) this.f9319c).f12459a, (LookupItem.LookupItemPtr) this.f9320d);
                System.currentTimeMillis();
                System.currentTimeMillis();
                if (C2847q.f9330o) {
                    return;
                }
                Int64Vector.Int64VectorPtr itemsPersistentIDs = sVPlaylistSessionSRef.get().getItemsPersistentIDs();
                if ((itemsPersistentIDs != null ? itemsPersistentIDs.get() : null) != null) {
                    long size = itemsPersistentIDs.get().size();
                    if (sVPlaylistSessionSRef.get() == null) {
                        C2847q.m4692d("addEntity 2");
                    }
                    sVPlaylistSessionSRef.get().setIdsToAdd(itemsPersistentIDs.get(), false);
                    if (0 <= size) {
                        long j10 = 0;
                        while (true) {
                            if (C2847q.f9330o && j10 % ((long) 10) == 0) {
                                return;
                            }
                            int i10 = (int) j10;
                            if (c2847q.m4695c()) {
                                SVEntityNative.SVEntitySRef itemAtIdx = sVPlaylistSessionSRef.get().getItemAtIdx(i10);
                                if ((itemAtIdx != null ? itemAtIdx.get() : null) != null) {
                                    try {
                                        basePlaybackItemM1109g = C0563a.m1109g(itemAtIdx);
                                    } catch (C0076b e10) {
                                        e10.printStackTrace();
                                        basePlaybackItemM1109g = null;
                                    }
                                    itemAtIdx.deallocate();
                                }
                                if (basePlaybackItemM1109g != null) {
                                    c2847q.m4694b(new C2831a(basePlaybackItemM1109g, null));
                                }
                                if (j10 != size) {
                                    j10++;
                                }
                            } else {
                                C2847q.m4692d("getEntityAtIdx");
                            }
                            basePlaybackItemM1109g = null;
                            if (basePlaybackItemM1109g != null) {
                                c2847q.m4694b(new C2831a(basePlaybackItemM1109g, null));
                            }
                            if (j10 != size) {
                                j10++;
                            }
                        }
                    }
                    System.currentTimeMillis();
                    break;
                }
                c2847q.saveActiveSession();
                c2847q.m4696e();
                return;
            default:
                AudioTrack audioTrack = (AudioTrack) this.f9318b;
                Handler handler = (Handler) this.f9319c;
                final C0549w c0549w = (C0549w) this.f9320d;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new Runnable() { // from class: K3.w
                            @Override // java.lang.Runnable
                            public final void run() {
                                C0549w c0549w2 = c0549w;
                                c0549w2.getClass();
                                if (Thread.currentThread() == c0549w2.f1813b) {
                                    c0549w2.m1055f(-1, new C2444A(2));
                                }
                            }
                        });
                    }
                    synchronized (C3199x.f10561q) {
                        try {
                            int i11 = C3199x.f10563s - 1;
                            C3199x.f10563s = i11;
                            if (i11 == 0) {
                                ScheduledExecutorService scheduledExecutorService = C3199x.f10562r;
                                scheduledExecutorService.getClass();
                                scheduledExecutorService.shutdown();
                                C3199x.f10562r = null;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return;
                } catch (Throwable th3) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new Runnable() { // from class: K3.w
                            @Override // java.lang.Runnable
                            public final void run() {
                                C0549w c0549w2 = c0549w;
                                c0549w2.getClass();
                                if (Thread.currentThread() == c0549w2.f1813b) {
                                    c0549w2.m1055f(-1, new C2444A(2));
                                }
                            }
                        });
                    }
                    synchronized (C3199x.f10561q) {
                        try {
                            int i12 = C3199x.f10563s - 1;
                            C3199x.f10563s = i12;
                            if (i12 == 0) {
                                ScheduledExecutorService scheduledExecutorService2 = C3199x.f10562r;
                                scheduledExecutorService2.getClass();
                                scheduledExecutorService2.shutdown();
                                C3199x.f10562r = null;
                            }
                            throw th3;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
        }
    }
}
