package G;

import F9.k;
import Gj.A;
import H3.f;
import I3.C1281b0;
import N8.d;
import Nj.C1691c;
import Nj.C1693d;
import Nj.C1709l;
import Nj.C1727u0;
import Nj.InterfaceC1721r0;
import Nj.N;
import R3.J;
import Rb.r;
import W.L;
import android.database.Cursor;
import android.view.MotionEvent;
import com.apple.android.music.library3.W;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.StoreMediaItemMapper;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.n;
import p042bi.s;
import p042bi.x;
import p150gi.i;
import p173i1.C5058o;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f4528a = 0;

    public static final void b(final d dVar, final String id2, final Object obj, final p308oi.a debugLabel, final p308oi.a logImpression, p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        p308oi.a aVar2;
        final p308oi.a aVar3;
        final p308oi.a aVar4;
        int i13;
        l.g(id2, "id");
        l.g(debugLabel, "debugLabel");
        l.g(logImpression, "logImpression");
        C6994q c6994qI = interfaceC6988n.i(721179898);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(dVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(id2) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(obj) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.C(debugLabel) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c6994qI.C(logImpression) ? 16384 : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            if ((i11 & 32) == 0) {
                aVar2 = aVar;
                if (c6994qI.C(aVar2)) {
                    i13 = 131072;
                }
                i12 |= i13;
            } else {
                aVar2 = aVar;
            }
            i13 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
            i12 |= i13;
        } else {
            aVar2 = aVar;
        }
        if ((74899 & i12) == 74898 && c6994qI.j()) {
            c6994qI.I();
            aVar4 = aVar2;
        } else {
            c6994qI.z0();
            int i14 = i10 & 1;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            boolean z10 = true;
            if (i14 != 0 && !c6994qI.g0()) {
                c6994qI.I();
                if ((i11 & 32) != 0) {
                    i12 &= -458753;
                }
            } else if ((i11 & 32) != 0) {
                c6994qI.P(1198976242);
                boolean zC = c6994qI.C(dVar) | ((i12 & 112) == 32);
                Object objA = c6994qI.A();
                if (zC || objA == c0912a) {
                    objA = new r(dVar, 0, id2);
                    c6994qI.t(objA);
                }
                aVar2 = (p308oi.a) objA;
                c6994qI.Y(false);
                i12 &= -458753;
            }
            c6994qI.Z();
            if (dVar == null || A.Q(id2)) {
                final p308oi.a aVar5 = aVar2;
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: Rb.s
                        @Override // p308oi.p
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            p308oi.a aVar6 = aVar5;
                            G.b.b(dVar, id2, obj, debugLabel, logImpression, aVar6, (InterfaceC6988n) obj2, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            c6994qI.P(1198981741);
            boolean zC2 = ((i12 & 112) == 32) | ((i12 & 7168) == 2048) | ((57344 & i12) == 16384) | c6994qI.C(dVar);
            if ((((458752 & i12) ^ 196608) <= 131072 || !c6994qI.O(aVar2)) && (i12 & 196608) != 131072) {
                z10 = false;
            }
            boolean z11 = zC2 | z10;
            Object objA2 = c6994qI.A();
            if (z11 || objA2 == c0912a) {
                aVar3 = aVar2;
                p308oi.l lVar = new p308oi.l() { // from class: Rb.t
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        S DisposableEffect = (S) obj2;
                        kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                        logImpression.invoke();
                        N8.d dVar2 = dVar;
                        String str = id2;
                        dVar2.b(str);
                        return new v(debugLabel, str, aVar3, dVar2);
                    }
                };
                c6994qI.t(lVar);
                objA2 = lVar;
            } else {
                aVar3 = aVar2;
            }
            c6994qI.Y(false);
            V.a(id2, obj, (p308oi.l) objA2, c6994qI);
            aVar4 = aVar3;
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p() { // from class: Rb.u
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p308oi.a aVar6 = aVar4;
                    G.b.b(dVar, id2, obj, debugLabel, logImpression, aVar6, (InterfaceC6988n) obj2, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(mk.a aVar, mk.c cVar, String str) {
        mk.d.f65636i.fine(cVar.f65630b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + aVar.f65624a);
    }

    public static final Object d(Collection collection, i iVar) throws Throwable {
        if (collection.isEmpty()) {
            return x.f36258a;
        }
        N[] nArr = (N[]) collection.toArray(new N[0]);
        C1691c c1691c = new C1691c(nArr);
        C1709l c1709l = new C1709l(1, W.c(iVar));
        c1709l.s();
        int length = nArr.length;
        C1691c.a[] aVarArr = new C1691c.a[length];
        for (int i10 = 0; i10 < length; i10++) {
            N n10 = nArr[i10];
            n10.start();
            C1691c.a aVar = new C1691c.a(c1709l);
            aVar.f13606f = C1727u0.l(n10, aVar);
            Unit unit = Unit.f62964a;
            aVarArr[i10] = aVar;
        }
        C1691c.b bVar = new C1691c.b(aVarArr);
        for (int i11 = 0; i11 < length; i11++) {
            C1691c.a aVar2 = aVarArr[i11];
            aVar2.getClass();
            C1691c.a.f13604h.set(aVar2, bVar);
        }
        if (c1709l.w()) {
            bVar.b();
        } else {
            c1709l.v(bVar);
        }
        Object objR = c1709l.r();
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    public static p064ci.i e(p064ci.i iVar) {
        p064ci.c<E, ?> cVar = iVar.f37345a;
        cVar.b();
        return cVar.f37327j > 0 ? iVar : p064ci.i.f37344b;
    }

    public static final void f(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException(F9.c.a(i10, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final H8.b g(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        long j10 = cursor.getLong(cursor.getColumnIndex(StoreMediaItemMapper.COLUMN_PERSISTENT_ID));
        long j11 = cursor.getLong(cursor.getColumnIndex("playback_id"));
        int i10 = cursor.getInt(cursor.getColumnIndex("playback_endpoint_type"));
        int i11 = cursor.getInt(cursor.getColumnIndex("media_type"));
        String string = cursor.getString(cursor.getColumnIndex("title"));
        if (string == null) {
            string = "null";
        }
        long j12 = cursor.getLong(cursor.getColumnIndex("album_persistent_id"));
        long j13 = cursor.getLong(cursor.getColumnIndex("playlist_persistent_id"));
        long j14 = cursor.getLong(cursor.getColumnIndex("artist_id"));
        String string2 = cursor.getString(cursor.getColumnIndex("artist_name"));
        int i12 = cursor.getInt(cursor.getColumnIndex("track_number"));
        int i13 = cursor.getInt(cursor.getColumnIndex("disc_number"));
        int i14 = cursor.getInt(cursor.getColumnIndex("download_state"));
        int i15 = cursor.getInt(cursor.getColumnIndex("download_progress"));
        int i16 = cursor.getInt(cursor.getColumnIndex("file_size"));
        int i17 = cursor.getInt(cursor.getColumnIndex("retry_count"));
        String string3 = cursor.getString(cursor.getColumnIndex("artwork_token"));
        boolean z10 = cursor.getInt(cursor.getColumnIndex("explicit_content")) > 0;
        String string4 = cursor.getString(cursor.getColumnIndex("download_params"));
        if (string4 == null) {
            string4 = "";
        }
        return new H8.b(new H8.a(j10, j11, i10, i11, string, j12, j13, j14, string2, i12, i13, i14, i15, i16, i17, string3, z10, string4, cursor.getInt(cursor.getColumnIndex("has_lyrics")) > 0));
    }

    public static final H8.b h(BasePlaybackItem playbackItem) {
        l.g(playbackItem, "playbackItem");
        long persistentId = playbackItem.getPersistentId();
        String id2 = playbackItem.getId();
        l.f(id2, "getId(...)");
        long j10 = Long.parseLong(id2);
        int playbackEndpointType = playbackItem.getPlaybackEndpointType();
        int contentType = playbackItem.getContentType();
        String title = playbackItem.getTitle();
        l.f(title, "getTitle(...)");
        long collectionPersistentId = playbackItem.getCollectionPersistentId();
        long collectionPersistentId2 = playbackItem.getCollectionPersistentId();
        String artistId = playbackItem.getArtistId();
        return new H8.b(new H8.a(persistentId, j10, playbackEndpointType, contentType, title, collectionPersistentId, collectionPersistentId2, artistId != null ? Long.parseLong(artistId) : 0L, playbackItem.getArtistName(), playbackItem.trackNumber, playbackItem.discNumber, G8.A.NONE.a(), 0, 0, 0, playbackItem.getArtworkToken(), playbackItem.isExplicit(), playbackItem.getDownloadParams(), playbackItem.hasLyrics()));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.List] */
    public static final ArrayList i(N0.a aVar) {
        int[] iArr = {BR.inviter_email_id, BR.isActionDisabled, BR.isActivated, BR.isAvailable, 207, 125, -127, 126665345, 200};
        int size = aVar.f12643a.size();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            ?? r10 = aVar.f12643a;
            N0.d dVar = (N0.d) r10.get(i10);
            if (!n.M(dVar.f12645a, iArr)) {
                if (dVar.f12645a == 100) {
                    int i12 = i10 + 2;
                    if (i12 < size && ((N0.d) r10.get(i12)).f12645a == 1000) {
                        break;
                    }
                    s.N(arrayList);
                } else {
                    arrayList.add(dVar);
                }
            }
            i10 = i11;
        }
        return arrayList;
    }

    public static final int j(int i10, L l, Object obj) {
        int iB;
        return (obj == null || l.getItemCount() == 0 || (i10 < l.getItemCount() && obj.equals(l.f(i10))) || (iB = l.b(obj)) == -1) ? i10 : iB;
    }

    public static final String k(long j10) {
        String strB;
        if (j10 <= -999500000) {
            strB = k.b((j10 - ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        } else if (j10 <= -999500) {
            strB = k.b((j10 - ((long) 500000)) / ((long) 1000000), " ms", new StringBuilder());
        } else if (j10 <= 0) {
            strB = k.b((j10 - ((long) 500)) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), " µs", new StringBuilder());
        } else if (j10 < 999500) {
            strB = k.b((j10 + ((long) 500)) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), " µs", new StringBuilder());
        } else if (j10 < 999500000) {
            strB = k.b((j10 + ((long) 500000)) / ((long) 1000000), " ms", new StringBuilder());
        } else {
            strB = k.b((j10 + ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strB}, 1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object l(Collection collection, p150gi.c cVar) {
        C1693d c1693d;
        Iterator it;
        if (cVar instanceof C1693d) {
            c1693d = (C1693d) cVar;
            int i10 = c1693d.f13612c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1693d.f13612c = i10 - Integer.MIN_VALUE;
            } else {
                c1693d = new C1693d(cVar);
            }
        } else {
            c1693d = new C1693d(cVar);
        }
        Object obj = c1693d.f13611b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1693d.f13612c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            it = collection.iterator();
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = c1693d.f13610a;
            p020ai.r.b(obj);
        }
        while (it.hasNext()) {
            InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) it.next();
            c1693d.f13610a = it;
            c1693d.f13612c = 1;
            if (interfaceC1721r0.L(c1693d) == aVar) {
                return aVar;
            }
        }
        return Unit.f62964a;
    }

    public static Set m(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        l.f(setSingleton, "singleton(...)");
        return setSingleton;
    }

    public static final void n(C5058o c5058o, long j10, p308oi.l lVar, boolean z10) {
        MotionEvent motionEventA = c5058o.a();
        if (motionEventA == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
        }
        int action = motionEventA.getAction();
        if (z10) {
            motionEventA.setAction(3);
        }
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        motionEventA.offsetLocation(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
        lVar.invoke(motionEventA);
        motionEventA.offsetLocation(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
        motionEventA.setAction(action);
    }

    public static final boolean o(Throwable th2, p308oi.a aVar) {
        N0.k kVar;
        l.g(th2, "<this>");
        List<Throwable> listB = p189ii.b.f59901a.b(th2);
        int size = listB.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            if (listB.get(i10) instanceof N0.k) {
                return false;
            }
        }
        try {
            N0.a aVar2 = (N0.a) aVar.invoke();
            if (aVar2 != null && !((Collection) aVar2.f12643a).isEmpty()) {
                z10 = true;
            }
            if (z10) {
                l.d(aVar2);
                kVar = new N0.k(aVar2);
            } else {
                kVar = null;
            }
        } catch (Throwable th3) {
            kVar = th3;
        }
        if (kVar != null) {
            L0.a.g(th2, kVar);
        }
        return z10;
    }

    @Override // R3.J
    public int a(C1281b0 c1281b0, f fVar, int i10) {
        fVar.f6053a = 4;
        return -4;
    }

    @Override // R3.J
    public boolean isReady() {
        return true;
    }

    @Override // R3.J
    public int skipData(long j10) {
        return 0;
    }

    @Override // R3.J
    public void maybeThrowError() {
    }
}
