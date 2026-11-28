package p242la;

import C4.f;
import F3.m;
import G5.d;
import J3.C1344j;
import K.U;
import M0.g;
import Nj.G;
import Q.k;
import Qj.InterfaceC1833h;
import Qj.m0;
import Rb.A;
import Rb.I;
import Sb.C2155a2;
import Sb.C2214i5;
import Sb.C2216j0;
import Sb.X;
import Ua.V;
import V0.C2558y;
import Vb.C2576h;
import Z2.C2762k;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.AppleCurator;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Movie;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.UploadedVideo;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.F;
import com.apple.android.music.utils.J;
import com.google.android.exoplayer2.C;
import com.google.android.gms.internal.measurement.C4609h0;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p003a0.h;
import p020ai.r;
import p020ai.t;
import p024b0.P1;
import p033b9.C3101o;
import p042bi.n;
import p150gi.e;
import p150gi.i;
import p221k8.V1;
import p268mh.C5525w;
import p308oi.p;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B1 {

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.profiles2.ArtistSpotlightKt$rememberSpotlightActionState$1$1", f = "ArtistSpotlight.kt", l = {BR.highlightScale}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C2214i5 f63487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Integer> f63488c;

        /* JADX INFO: renamed from: la.B1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0753a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC7000t0<Integer> f63489a;

            public C0753a(InterfaceC7000t0<Integer> interfaceC7000t0) {
                this.f63489a = interfaceC7000t0;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue != 100 && iIntValue != 4) {
                    this.f63489a.setValue(Integer.valueOf(iIntValue));
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2214i5 c2214i5, InterfaceC7000t0<Integer> interfaceC7000t0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f63487b = c2214i5;
            this.f63488c = interfaceC7000t0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f63487b, this.f63488c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f63486a;
            if (i10 == 0) {
                r.b(obj);
                m0 m0VarL = f.l(new d(this.f63487b, 8));
                C0753a c0753a = new C0753a(this.f63488c);
                this.f63486a = 1;
                if (m0VarL.collect(c0753a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(M1 spotlightCallbacks, C5525w c5525w, InterfaceC6988n interfaceC6988n, int i10) {
        MediaEntity mediaEntity;
        l.g(spotlightCallbacks, "spotlightCallbacks");
        C6994q c6994qI = interfaceC6988n.i(1232132356);
        int i11 = (c6994qI.O(spotlightCallbacks) ? 4 : 2) | i10 | (c6994qI.O(c5525w) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Relationship relationship = spotlightCallbacks.f63644a;
            MediaEntity[] entities = relationship != null ? relationship.getEntities() : null;
            if (entities == null || (mediaEntity = (MediaEntity) n.S(entities)) == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new C2762k(i10, 2, spotlightCallbacks, c5525w);
                    return;
                }
                return;
            }
            p069d1.a aVar = (p069d1.a) c6994qI.y(C5675o0.l);
            c6994qI.P(-576223258);
            boolean zO = c6994qI.O(entities);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = n.m0(entities);
                c6994qI.t(objA);
            }
            List list = (List) objA;
            c6994qI.Y(false);
            O0.i.a aVar2 = O0.i.a.f14365a;
            c6994qI.P(-576208891);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = C1344j.c(c6994qI);
            }
            k kVar = (k) objA2;
            c6994qI.Y(false);
            c6994qI.P(-576215102);
            int i12 = i11 & 14;
            boolean zC = c6994qI.C(aVar) | (i12 == 4) | c6994qI.C(list);
            Object objA3 = c6994qI.A();
            if (zC || objA3 == c0912a) {
                objA3 = new P1(aVar, spotlightCallbacks, list, 3);
                c6994qI.t(objA3);
            }
            p308oi.a aVar3 = (p308oi.a) objA3;
            c6994qI.Y(false);
            c6994qI.P(-576219076);
            boolean zC2 = c6994qI.C(list) | (i12 == 4);
            Object objA4 = c6994qI.A();
            if (zC2 || objA4 == c0912a) {
                objA4 = new X(spotlightCallbacks, 3, list);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            O0.i iVarD = U.d(aVar2, kVar, null, false, aVar3, (p308oi.a) objA4, BR.topBody);
            if (mediaEntity instanceof Concert) {
                c6994qI.P(-682488449);
                b((Concert) mediaEntity, iVarD, spotlightCallbacks.f63645b, c6994qI, 0);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-682375299);
                c(mediaEntity, iVarD, c5525w, spotlightCallbacks.f63645b, spotlightCallbacks.f63646c, spotlightCallbacks.f63649f, spotlightCallbacks.f63650g, c6994qI, (i11 << 3) & 896);
                c6994qI.Y(false);
            }
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new C2155a2(i10, 3, spotlightCallbacks, c5525w);
        }
    }

    public static final void b(final Concert concert, O0.i iVar, String str, InterfaceC6988n interfaceC6988n, final int i10) {
        final Concert concert2;
        String artworkBGColor;
        final O0.i iVar2 = iVar;
        final String str2 = str;
        C6994q c6994qI = interfaceC6988n.i(111065139);
        int i11 = (c6994qI.C(concert) ? 4 : 2) | i10 | (c6994qI.O(iVar2) ? 32 : 16) | (c6994qI.O(str2) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            concert2 = concert;
        } else {
            LocalDateTime startLocalDateTime = concert.getStartLocalDateTime();
            if (startLocalDateTime == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p(iVar2, str2, i10) { // from class: la.y1

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ O0.i f64270b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ String f64271c;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(1);
                            B1.b(this.f64269a, this.f64270b, this.f64271c, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            ZoneId zoneId = concert.getZoneId();
            if (zoneId == null) {
                S0 s0A1 = c6994qI.a0();
                if (s0A1 != null) {
                    s0A1.f85921d = new V(concert, iVar, str2, i10, 1);
                    return;
                }
                return;
            }
            concert2 = concert;
            MediaEntity venue = concert2.getVenue();
            MediaEntity artist = concert2.getArtist();
            C2558y c2558y = (artist == null || (artworkBGColor = artist.getArtworkBGColor()) == null) ? null : new C2558y(m.c(F.o(artworkBGColor)));
            Date dateFrom = Date.from(startLocalDateTime.atZone(zoneId).toInstant());
            String strF = C4609h0.f(concert2);
            String title = venue != null ? venue.getTitle() : null;
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            l.d(dateFrom);
            iVar2 = iVar;
            V1.a(iVar2, str, strF, title, J.t(context, dateFrom, zoneId), startLocalDateTime, artist != null ? artist.getImageUrl() : null, c2558y, artist != null ? artist.getImageAspectRatio() : 1.0f, h.f28635a, null, C4170q0.c(concert2), c6994qI, (i11 >> 3) & 126);
            str2 = str;
        }
        S0 s0A2 = c6994qI.a0();
        if (s0A2 != null) {
            s0A2.f85921d = new p(iVar2, str2, i10) { // from class: la.z1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ O0.i f64286b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f64287c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    B1.b(this.f64285a, this.f64286b, this.f64287c, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(MediaEntity mediaEntity, O0.i iVar, C5525w c5525w, String str, A a10, R4.i iVar2, G5.f fVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        O0.i iVar3;
        C5525w c5525w2;
        C6994q c6994qI = interfaceC6988n.i(-2036795013);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            iVar3 = iVar;
            i11 |= c6994qI.O(iVar3) ? 32 : 16;
        } else {
            iVar3 = iVar;
        }
        if ((i10 & BR.showDescription) == 0) {
            c5525w2 = c5525w;
            i11 |= c6994qI.O(c5525w2) ? 256 : 128;
        } else {
            c5525w2 = c5525w;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(str) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(a10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(iVar2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(fVar) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            C2214i5 c2214i5G = g(mediaEntity, c6994qI, i11 & 14);
            String strD = d(context, mediaEntity, str, a10, I.a(c6994qI));
            String strE = e(context, mediaEntity, a10);
            c6994qI.P(1835713008);
            boolean z10 = (458752 & i11) == 131072;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C2216j0(iVar2, 7);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C2576h.a(mediaEntity, iVar3, strD, strE, c2214i5G, c5525w2, (p308oi.l) objA, fVar, c6994qI, ((i11 << 6) & 234881024) | (i11 & 126) | ((i11 << 12) & 3670016));
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new A1(mediaEntity, iVar, c5525w, str, a10, iVar2, fVar, i10);
        }
    }

    public static final String d(Context context, MediaEntity mediaEntity, String str, A shelf, boolean z10) {
        EditorialNotes editorialNotes;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity2;
        List<String> list;
        l.g(context, "context");
        l.g(shelf, "shelf");
        if (mediaEntity instanceof Album) {
            Map<String, List<String>> map = shelf.f16964b;
            l.g(map, "<this>");
            List<String> list2 = map.get(Relationship.ALBUMS_RELATIONSHIP_KEY);
            if ((list2 == null || !list2.contains("artist-notes")) && ((list = map.get(Relationship.ALBUMS_RELATIONSHIP_KEY)) == null || !list.contains("short-editorial-notes"))) {
                t tVar = p223ka.d.f62653a;
                return ka.d.a.e(context, mediaEntity);
            }
            if (z10) {
                return null;
            }
        } else {
            if (mediaEntity instanceof UploadedVideo) {
                Map<String, Relationship> relationships = mediaEntity.getRelationships();
                if (relationships == null || (relationship = relationships.get("curator")) == null || (entities = relationship.getEntities()) == null || (mediaEntity2 = (MediaEntity) n.S(entities)) == null) {
                    return null;
                }
                return mediaEntity2.getTitle();
            }
            if (mediaEntity instanceof MusicVideo) {
                t tVar2 = p223ka.d.f62653a;
                return ka.d.a.e(context, mediaEntity);
            }
            if (mediaEntity instanceof RadioStation) {
                Attributes attributes = mediaEntity.getAttributes();
                if (attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null) {
                    return null;
                }
                return editorialNotes.getStandard();
            }
        }
        return str;
    }

    public static final String e(Context context, MediaEntity mediaEntity, A shelf) {
        EditorialNotes editorialNotes;
        EditorialNotes editorialNotes2;
        String str;
        Integer availableTrackCount;
        EditorialNotes editorialNotes3;
        l.g(shelf, "shelf");
        if (mediaEntity instanceof Album) {
            Map<String, List<String>> map = shelf.f16964b;
            l.g(map, "<this>");
            List<String> list = map.get(Relationship.ALBUMS_RELATIONSHIP_KEY);
            if (list == null || !list.contains("artist-notes")) {
                List<String> list2 = map.get(Relationship.ALBUMS_RELATIONSHIP_KEY);
                if (list2 == null || !list2.contains("short-editorial-notes")) {
                    Album album = (Album) mediaEntity;
                    Attributes attributes = album.getAttributes();
                    if (attributes != null && (availableTrackCount = attributes.getAvailableTrackCount()) != null) {
                        return context.getResources().getQuantityString(R.plurals.song_number_available, availableTrackCount.intValue(), availableTrackCount);
                    }
                    t tVar = p223ka.d.f62653a;
                    return ka.d.a.i(context, album);
                }
                Attributes attributes2 = mediaEntity.getAttributes();
                if (attributes2 != null && (editorialNotes3 = attributes2.getEditorialNotes()) != null) {
                    return editorialNotes3.getShort();
                }
            } else {
                Attributes attributes3 = mediaEntity.getAttributes();
                if (attributes3 != null) {
                    return attributes3.getArtistName();
                }
            }
        } else {
            if (mediaEntity instanceof UploadedVideo) {
                Attributes attributes4 = mediaEntity.getAttributes();
                return f(attributes4 != null ? attributes4.getDurationInMilliseconds() : null);
            }
            if (mediaEntity instanceof MusicVideo) {
                Attributes attributes5 = mediaEntity.getAttributes();
                return f(attributes5 != null ? attributes5.getDurationInMillis() : null);
            }
            if (mediaEntity instanceof RadioStation) {
                Attributes attributes6 = mediaEntity.getAttributes();
                if (attributes6 != null && (editorialNotes2 = attributes6.getEditorialNotes()) != null && (str = editorialNotes2.getShort()) != null) {
                    String str2 = Gj.A.Q(str) ? null : str;
                    if (str2 != null) {
                        return str2;
                    }
                }
                String string = context.getString(((RadioStation) mediaEntity).isVideo() ? R.string.station : R.string.radio_station);
                l.f(string, "getString(...)");
                return string;
            }
            if (!(mediaEntity instanceof AppleCurator) && !(mediaEntity instanceof Playlist)) {
                return mediaEntity.getSubtitle();
            }
            Attributes attributes7 = mediaEntity.getAttributes();
            if (attributes7 != null && (editorialNotes = attributes7.getEditorialNotes()) != null) {
                return editorialNotes.getShort();
            }
        }
        return null;
    }

    public static final String f(Long l) {
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        return Bj.a.d((int) (jLongValue / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)), new StringBuilder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C2214i5 g(MediaEntity mediaEntity, InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-125480435);
        if (!(mediaEntity instanceof Playlist) && !(mediaEntity instanceof Album) && !(mediaEntity instanceof MusicVideo) && !(mediaEntity instanceof Movie)) {
            interfaceC6988n.J();
            return null;
        }
        Object[] objArr = {mediaEntity.getId()};
        interfaceC6988n.P(314343713);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = new C3101o(3);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n, 48);
        interfaceC6988n.P(314359491);
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj) {
            g gVarA = g.a.a();
            p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
            g gVarB = g.a.b(gVarA);
            try {
                int iIntValue = ((Number) interfaceC7000t0.getValue()).intValue();
                g.a.d(gVarA, gVarB, lVarE);
                objA2 = Integer.valueOf(iIntValue);
                interfaceC6988n.t(objA2);
            } catch (Throwable th2) {
                g.a.d(gVarA, gVarB, lVarE);
                throw th2;
            }
        }
        int iIntValue2 = ((Number) objA2).intValue();
        interfaceC6988n.J();
        C2214i5 c2214i5L = p423ue.a.l(mediaEntity, iIntValue2, interfaceC6988n, (i10 & 14) | BR.textColorOverride, 0);
        String id2 = mediaEntity.getId();
        interfaceC6988n.P(314380788);
        boolean zO = interfaceC6988n.O(c2214i5L) | interfaceC6988n.O(interfaceC7000t0);
        Object objA3 = interfaceC6988n.A();
        if (zO || objA3 == obj) {
            objA3 = new a(c2214i5L, interfaceC7000t0, null);
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        p506z0.V.f(c2214i5L, id2, (p) objA3, interfaceC6988n);
        interfaceC6988n.J();
        return c2214i5L;
    }
}
