package J6;

import C3.C1004w;
import K3.C1620x;
import android.media.AudioTrack;
import android.os.Handler;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.music.model.BasePlaybackItem;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9209d;

    public /* synthetic */ m(Object obj, Object obj2, Object obj3, int i10) {
        this.f9206a = i10;
        this.f9207b = obj;
        this.f9208c = obj2;
        this.f9209d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0128  */
    /* JADX WARN: Code duplicated, block: B:75:0x0134 A[LOOP:0: B:52:0x00e9->B:75:0x0134, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x0138 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        BasePlaybackItem basePlaybackItemG;
        switch (this.f9206a) {
            case 0:
                System.currentTimeMillis();
                q qVar = (q) this.f9207b;
                if (qVar.f9226g.get() == null) {
                    q.d("addEntity 1");
                }
                SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = qVar.f9226g;
                sVPlaylistSessionSRef.get().addEntity(((M6.d) this.f9208c).f12307a, (LookupItem.LookupItemPtr) this.f9209d);
                System.currentTimeMillis();
                System.currentTimeMillis();
                if (q.f9219o) {
                    return;
                }
                Int64Vector.Int64VectorPtr itemsPersistentIDs = sVPlaylistSessionSRef.get().getItemsPersistentIDs();
                if ((itemsPersistentIDs != null ? itemsPersistentIDs.get() : null) != null) {
                    long size = itemsPersistentIDs.get().size();
                    if (sVPlaylistSessionSRef.get() == null) {
                        q.d("addEntity 2");
                    }
                    sVPlaylistSessionSRef.get().setIdsToAdd(itemsPersistentIDs.get(), false);
                    if (0 <= size) {
                        long j10 = 0;
                        while (true) {
                            if (q.f9219o && j10 % ((long) 10) == 0) {
                                return;
                            }
                            int i10 = (int) j10;
                            if (qVar.c()) {
                                SVEntityNative.SVEntitySRef itemAtIdx = sVPlaylistSessionSRef.get().getItemAtIdx(i10);
                                if ((itemAtIdx != null ? itemAtIdx.get() : null) != null) {
                                    try {
                                        basePlaybackItemG = C6.a.g(itemAtIdx);
                                    } catch (A6.b e10) {
                                        e10.printStackTrace();
                                        basePlaybackItemG = null;
                                    }
                                    itemAtIdx.deallocate();
                                }
                                if (basePlaybackItemG != null) {
                                    qVar.b(new a(basePlaybackItemG, null));
                                }
                                if (j10 != size) {
                                    j10++;
                                }
                            } else {
                                q.d("getEntityAtIdx");
                            }
                            basePlaybackItemG = null;
                            if (basePlaybackItemG != null) {
                                qVar.b(new a(basePlaybackItemG, null));
                            }
                            if (j10 != size) {
                                j10++;
                            }
                        }
                    }
                    System.currentTimeMillis();
                    break;
                }
                qVar.saveActiveSession();
                qVar.e();
                return;
            default:
                AudioTrack audioTrack = (AudioTrack) this.f9207b;
                Handler handler = (Handler) this.f9208c;
                final C1004w c1004w = (C1004w) this.f9209d;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new Runnable() { // from class: K3.w
                            @Override // java.lang.Runnable
                            public final void run() {
                                C1004w c1004w2 = c1004w;
                                c1004w2.getClass();
                                if (Thread.currentThread() == c1004w2.f1819b) {
                                    c1004w2.f(-1, new J3.A(2));
                                }
                            }
                        });
                    }
                    synchronized (C1620x.f10442q) {
                        try {
                            int i11 = C1620x.f10444s - 1;
                            C1620x.f10444s = i11;
                            if (i11 == 0) {
                                ScheduledExecutorService scheduledExecutorService = C1620x.f10443r;
                                scheduledExecutorService.getClass();
                                scheduledExecutorService.shutdown();
                                C1620x.f10443r = null;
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
                                C1004w c1004w2 = c1004w;
                                c1004w2.getClass();
                                if (Thread.currentThread() == c1004w2.f1819b) {
                                    c1004w2.f(-1, new J3.A(2));
                                }
                            }
                        });
                    }
                    synchronized (C1620x.f10442q) {
                        try {
                            int i12 = C1620x.f10444s - 1;
                            C1620x.f10444s = i12;
                            if (i12 == 0) {
                                ScheduledExecutorService scheduledExecutorService2 = C1620x.f10443r;
                                scheduledExecutorService2.getClass();
                                scheduledExecutorService2.shutdown();
                                C1620x.f10443r = null;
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
