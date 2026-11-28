package p129G;

import ai.C8541r;
import android.database.Cursor;
import android.view.MotionEvent;
import bi.C10075n;
import bi.C10080s;
import bi.C10085x;
import ci.C10360c;
import ci.C10366i;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.StoreMediaItemMapper;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mk.AbstractC20708a;
import mk.C20710c;
import mk.C20711d;
import p118F9.C1357c;
import p118F9.C1365k;
import p129G.C1477b;
import p138G8.EnumC1579A;
import p149Gj.C1708A;
import p154H3.C1890f;
import p159H8.C1908a;
import p159H8.C1909b;
import p174I3.C2209b0;
import p234L0.C3408a;
import p274N0.C3785a;
import p274N0.C3788d;
import p274N0.C3795k;
import p282N8.C3932d;
import p292Nj.C4093c;
import p292Nj.C4095d;
import p292Nj.C4111l;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4066N;
import p292Nj.InterfaceC4124r0;
import p360R3.InterfaceC4966J;
import p368Rb.C5072r;
import p457W.InterfaceC7298L;
import p683i1.C19072o;
import p698ii.C19217b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: G.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1477b implements InterfaceC4966J {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f4548a = 0;

    /* JADX INFO: renamed from: b */
    public static final void m2528b(final C3932d c3932d, final String id2, final Object obj, final InterfaceC21222a debugLabel, final InterfaceC21222a logImpression, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC21222a interfaceC21222a2;
        final InterfaceC21222a interfaceC21222a3;
        final InterfaceC21222a interfaceC21222a4;
        int i13;
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(debugLabel, "debugLabel");
        C19981l.m26525g(logImpression, "logImpression");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(721179898);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(c3932d) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(id2) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(obj) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(debugLabel) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(logImpression) ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            if ((i11 & 32) == 0) {
                interfaceC21222a2 = interfaceC21222a;
                if (c25613qMo31819i.mo31797C(interfaceC21222a2)) {
                    i13 = 131072;
                }
                i12 |= i13;
            } else {
                interfaceC21222a2 = interfaceC21222a;
            }
            i13 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            i12 |= i13;
        } else {
            interfaceC21222a2 = interfaceC21222a;
        }
        if ((74899 & i12) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a4 = interfaceC21222a2;
        } else {
            c25613qMo31819i.m31941z0();
            int i14 = i10 & 1;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            boolean z10 = true;
            if (i14 != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
                if ((i11 & 32) != 0) {
                    i12 &= -458753;
                }
            } else if ((i11 & 32) != 0) {
                c25613qMo31819i.mo31810P(1198976242);
                boolean zMo31797C = c25613qMo31819i.mo31797C(c3932d) | ((i12 & 112) == 32);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new C5072r(c3932d, 0, id2);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC21222a2 = (InterfaceC21222a) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                i12 &= -458753;
            }
            c25613qMo31819i.m31918Z();
            if (c3932d == null || C1708A.m2860Q(id2)) {
                final InterfaceC21222a interfaceC21222a5 = interfaceC21222a2;
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Rb.s
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            InterfaceC21222a interfaceC21222a6 = interfaceC21222a5;
                            C1477b.m2528b(c3932d, id2, obj, debugLabel, logImpression, interfaceC21222a6, (InterfaceC25604n) obj2, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            c25613qMo31819i.mo31810P(1198981741);
            boolean zMo31797C2 = ((i12 & 112) == 32) | ((i12 & 7168) == 2048) | ((57344 & i12) == 16384) | c25613qMo31819i.mo31797C(c3932d);
            if ((((458752 & i12) ^ 196608) <= 131072 || !c25613qMo31819i.mo31809O(interfaceC21222a2)) && (i12 & 196608) != 131072) {
                z10 = false;
            }
            boolean z11 = zMo31797C2 | z10;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A2 == c26305a) {
                interfaceC21222a3 = interfaceC21222a2;
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: Rb.t
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        C25549S DisposableEffect = (C25549S) obj2;
                        C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                        logImpression.invoke();
                        C3932d c3932d2 = c3932d;
                        String str = id2;
                        c3932d2.m6029b(str);
                        return new C5076v(debugLabel, str, interfaceC21222a3, c3932d2);
                    }
                };
                c25613qMo31819i.mo31830t(interfaceC21233l);
                objMo31795A2 = interfaceC21233l;
            } else {
                interfaceC21222a3 = interfaceC21222a2;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31748a(id2, obj, (InterfaceC21233l) objMo31795A2, c25613qMo31819i);
            interfaceC21222a4 = interfaceC21222a3;
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: Rb.u
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21222a interfaceC21222a6 = interfaceC21222a4;
                    C1477b.m2528b(c3932d, id2, obj, debugLabel, logImpression, interfaceC21222a6, (InterfaceC25604n) obj2, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m2529c(AbstractC20708a abstractC20708a, C20710c c20710c, String str) {
        C20711d.f67292i.fine(c20710c.f67286b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + abstractC20708a.f67280a);
    }

    /* JADX INFO: renamed from: d */
    public static final Object m2530d(Collection collection, AbstractC18781i abstractC18781i) throws Throwable {
        if (collection.isEmpty()) {
            return C10085x.f36819a;
        }
        InterfaceC4066N[] interfaceC4066NArr = (InterfaceC4066N[]) collection.toArray(new InterfaceC4066N[0]);
        C4093c c4093c = new C4093c(interfaceC4066NArr);
        C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18781i));
        c4111l.m6245s();
        int length = interfaceC4066NArr.length;
        C4093c.a[] aVarArr = new C4093c.a[length];
        for (int i10 = 0; i10 < length; i10++) {
            InterfaceC4066N interfaceC4066N = interfaceC4066NArr[i10];
            interfaceC4066N.start();
            C4093c.a aVar = new C4093c.a(c4111l);
            aVar.f13780f = C4130u0.m6268l(interfaceC4066N, aVar);
            Unit unit = Unit.f64582a;
            aVarArr[i10] = aVar;
        }
        C4093c.b bVar = new C4093c.b(aVarArr);
        for (int i11 = 0; i11 < length; i11++) {
            C4093c.a aVar2 = aVarArr[i11];
            aVar2.getClass();
            C4093c.a.f13778h.set(aVar2, bVar);
        }
        if (c4111l.m6249w()) {
            bVar.m6207b();
        } else {
            c4111l.m6248v(bVar);
        }
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    /* JADX INFO: renamed from: e */
    public static C10366i m2531e(C10366i c10366i) {
        C10360c<E, ?> c10360c = c10366i.f37928a;
        c10360c.m14842b();
        return c10360c.f37909j > 0 ? c10366i : C10366i.f37927b;
    }

    /* JADX INFO: renamed from: f */
    public static final void m2532f(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "Expected positive parallelism level, but got ").toString());
        }
    }

    /* JADX INFO: renamed from: g */
    public static final C1909b m2533g(Cursor cursor) {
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
        return new C1909b(new C1908a(j10, j11, i10, i11, string, j12, j13, j14, string2, i12, i13, i14, i15, i16, i17, string3, z10, string4, cursor.getInt(cursor.getColumnIndex("has_lyrics")) > 0));
    }

    /* JADX INFO: renamed from: h */
    public static final C1909b m2534h(BasePlaybackItem playbackItem) {
        C19981l.m26525g(playbackItem, "playbackItem");
        long persistentId = playbackItem.getPersistentId();
        String id2 = playbackItem.getId();
        C19981l.m26524f(id2, "getId(...)");
        long j10 = Long.parseLong(id2);
        int playbackEndpointType = playbackItem.getPlaybackEndpointType();
        int contentType = playbackItem.getContentType();
        String title = playbackItem.getTitle();
        C19981l.m26524f(title, "getTitle(...)");
        long collectionPersistentId = playbackItem.getCollectionPersistentId();
        long collectionPersistentId2 = playbackItem.getCollectionPersistentId();
        String artistId = playbackItem.getArtistId();
        return new C1909b(new C1908a(persistentId, j10, playbackEndpointType, contentType, title, collectionPersistentId, collectionPersistentId2, artistId != null ? Long.parseLong(artistId) : 0L, playbackItem.getArtistName(), playbackItem.trackNumber, playbackItem.discNumber, EnumC1579A.NONE.m2674a(), 0, 0, 0, playbackItem.getArtworkToken(), playbackItem.isExplicit(), playbackItem.getDownloadParams(), playbackItem.hasLyrics()));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: i */
    public static final ArrayList m2535i(C3785a c3785a) {
        int[] iArr = {C13449BR.inviter_email_id, C13449BR.isActionDisabled, C13449BR.isActivated, C13449BR.isAvailable, 207, 125, -127, 126665345, 200};
        int size = c3785a.f12797a.size();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            ?? r10 = c3785a.f12797a;
            C3788d c3788d = (C3788d) r10.get(i10);
            if (!C10075n.m14353M(c3788d.f12799a, iArr)) {
                if (c3788d.f12799a == 100) {
                    int i12 = i10 + 2;
                    if (i12 < size && ((C3788d) r10.get(i12)).f12799a == 1000) {
                        break;
                    }
                    C10080s.m14410N(arrayList);
                } else {
                    arrayList.add(c3788d);
                }
            }
            i10 = i11;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static final int m2536j(int i10, InterfaceC7298L interfaceC7298L, Object obj) {
        int iMo8788b;
        return (obj == null || interfaceC7298L.getItemCount() == 0 || (i10 < interfaceC7298L.getItemCount() && obj.equals(interfaceC7298L.mo8790f(i10))) || (iMo8788b = interfaceC7298L.mo8788b(obj)) == -1) ? i10 : iMo8788b;
    }

    /* JADX INFO: renamed from: k */
    public static final String m2537k(long j10) {
        String strM2298b;
        if (j10 <= -999500000) {
            strM2298b = C1365k.m2298b((j10 - ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        } else if (j10 <= -999500) {
            strM2298b = C1365k.m2298b((j10 - ((long) 500000)) / ((long) 1000000), " ms", new StringBuilder());
        } else if (j10 <= 0) {
            strM2298b = C1365k.m2298b((j10 - ((long) 500)) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), " µs", new StringBuilder());
        } else if (j10 < 999500) {
            strM2298b = C1365k.m2298b((j10 + ((long) 500)) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), " µs", new StringBuilder());
        } else if (j10 < 999500000) {
            strM2298b = C1365k.m2298b((j10 + ((long) 500000)) / ((long) 1000000), " ms", new StringBuilder());
        } else {
            strM2298b = C1365k.m2298b((j10 + ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strM2298b}, 1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public static final Object m2538l(Collection collection, AbstractC18775c abstractC18775c) {
        C4095d c4095d;
        Iterator it;
        if (abstractC18775c instanceof C4095d) {
            c4095d = (C4095d) abstractC18775c;
            int i10 = c4095d.f13786c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4095d.f13786c = i10 - Integer.MIN_VALUE;
            } else {
                c4095d = new C4095d(abstractC18775c);
            }
        } else {
            c4095d = new C4095d(abstractC18775c);
        }
        Object obj = c4095d.f13785b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4095d.f13786c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            it = collection.iterator();
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = c4095d.f13784a;
            C8541r.m11034b(obj);
        }
        while (it.hasNext()) {
            InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) it.next();
            c4095d.f13784a = it;
            c4095d.f13786c = 1;
            if (interfaceC4124r0.mo6130L(c4095d) == enumC18475a) {
                return enumC18475a;
            }
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: m */
    public static Set m2539m(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        C19981l.m26524f(setSingleton, "singleton(...)");
        return setSingleton;
    }

    /* JADX INFO: renamed from: n */
    public static final void m2540n(C19072o c19072o, long j10, InterfaceC21233l interfaceC21233l, boolean z10) {
        MotionEvent motionEventM25294a = c19072o.m25294a();
        if (motionEventM25294a == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
        }
        int action = motionEventM25294a.getAction();
        if (z10) {
            motionEventM25294a.setAction(3);
        }
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        motionEventM25294a.offsetLocation(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
        interfaceC21233l.invoke(motionEventM25294a);
        motionEventM25294a.offsetLocation(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
        motionEventM25294a.setAction(action);
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m2541o(Throwable th2, InterfaceC21222a interfaceC21222a) {
        C3795k c3795k;
        C19981l.m26525g(th2, "<this>");
        List<Throwable> listMo25598b = C19217b.f61469a.mo25598b(th2);
        int size = listMo25598b.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            if (listMo25598b.get(i10) instanceof C3795k) {
                return false;
            }
        }
        try {
            C3785a c3785a = (C3785a) interfaceC21222a.invoke();
            if (c3785a != null && !((Collection) c3785a.f12797a).isEmpty()) {
                z10 = true;
            }
            if (z10) {
                C19981l.m26522d(c3785a);
                c3795k = new C3795k(c3785a);
            } else {
                c3795k = null;
            }
        } catch (Throwable th3) {
            c3795k = th3;
        }
        if (c3795k != null) {
            C3408a.m5302g(th2, c3795k);
        }
        return z10;
    }

    @Override // p360R3.InterfaceC4966J
    /* JADX INFO: renamed from: a */
    public int mo2542a(C2209b0 c2209b0, C1890f c1890f, int i10) {
        c1890f.f6103a = 4;
        return -4;
    }

    @Override // p360R3.InterfaceC4966J
    public boolean isReady() {
        return true;
    }

    @Override // p360R3.InterfaceC4966J
    public int skipData(long j10) {
        return 0;
    }

    @Override // p360R3.InterfaceC4966J
    public void maybeThrowError() {
    }
}
