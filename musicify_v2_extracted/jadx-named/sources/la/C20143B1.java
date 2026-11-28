package la;

import ai.C8541r;
import ai.C8543t;
import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15501J;
import com.apple.android.music.utils.C15582q0;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p041Bj.C0433a;
import p048C4.C0558f;
import p112F3.C1255m;
import p135G5.C1548d;
import p135G5.C1550f;
import p149Gj.C1708A;
import p195J3.C2505j;
import p212K.C2980U;
import p234L0.C3411d;
import p253M0.AbstractC3574g;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p361R4.C5012i;
import p368Rb.C5046A;
import p368Rb.C5054I;
import p389Sb.C5982X;
import p389Sb.C6006a2;
import p389Sb.C6072i5;
import p389Sb.C6074j0;
import p429Ua.C6696V;
import p438V0.C7017y;
import p449Vb.C7135h;
import p520Z2.C8130k;
import p539a0.C8365h;
import p558b0.C9628P1;
import p567b9.C9894o;
import p592d1.InterfaceC18030a;
import p731k8.C19756V1;
import p733ka.C19876d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p899ue.C23512a;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: la.B1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20143B1 {

    /* JADX INFO: renamed from: la.B1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistSpotlightKt$rememberSpotlightActionState$1$1", m24904f = "ArtistSpotlight.kt", m24905l = {C13449BR.highlightScale}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f65111a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6072i5 f65112b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0<Integer> f65113c;

        /* JADX INFO: renamed from: la.B1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26242a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC25623t0<Integer> f65114a;

            public C26242a(InterfaceC25623t0<Integer> interfaceC25623t0) {
                this.f65114a = interfaceC25623t0;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue != 100 && iIntValue != 4) {
                    this.f65114a.setValue(Integer.valueOf(iIntValue));
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6072i5 c6072i5, InterfaceC25623t0<Integer> interfaceC25623t0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f65112b = c6072i5;
            this.f65113c = interfaceC25623t0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f65112b, this.f65113c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f65111a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4877m0 c4877m0M1097l = C0558f.m1097l(new C1548d(this.f65112b, 8));
                C26242a c26242a = new C26242a(this.f65113c);
                this.f65111a = 1;
                if (c4877m0M1097l.collect(c26242a, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m26669a(C20176M1 spotlightCallbacks, C20704w c20704w, InterfaceC25604n interfaceC25604n, int i10) {
        MediaEntity mediaEntity;
        C19981l.m26525g(spotlightCallbacks, "spotlightCallbacks");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1232132356);
        int i11 = (c25613qMo31819i.mo31809O(spotlightCallbacks) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(c20704w) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Relationship relationship = spotlightCallbacks.f65273a;
            MediaEntity[] entities = relationship != null ? relationship.getEntities() : null;
            if (entities == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) == null) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C8130k(i10, 2, spotlightCallbacks, c20704w);
                    return;
                }
                return;
            }
            InterfaceC18030a interfaceC18030a = (InterfaceC18030a) c25613qMo31819i.mo31835y(C21471o0.f69655l);
            c25613qMo31819i.mo31810P(-576223258);
            boolean zMo31809O = c25613qMo31819i.mo31809O(entities);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = C10075n.m14379m0(entities);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            List list = (List) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(-576208891);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = C2505j.m3997c(c25613qMo31819i);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-576215102);
            int i12 = i11 & 14;
            boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC18030a) | (i12 == 4) | c25613qMo31819i.mo31797C(list);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new C9628P1(interfaceC18030a, spotlightCallbacks, list, 3);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-576219076);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(list) | (i12 == 4);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C5982X(spotlightCallbacks, 3, list);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4802d = C2980U.m4802d(aVar, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) objMo31795A4, C13449BR.topBody);
            if (mediaEntity instanceof Concert) {
                c25613qMo31819i.mo31810P(-682488449);
                m26670b((Concert) mediaEntity, interfaceC4280iM4802d, spotlightCallbacks.f65274b, c25613qMo31819i, 0);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-682375299);
                m26671c(mediaEntity, interfaceC4280iM4802d, c20704w, spotlightCallbacks.f65274b, spotlightCallbacks.f65275c, spotlightCallbacks.f65278f, spotlightCallbacks.f65279g, c25613qMo31819i, (i11 << 3) & 896);
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new C6006a2(i10, 3, spotlightCallbacks, c20704w);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m26670b(final Concert concert, InterfaceC4280i interfaceC4280i, String str, InterfaceC25604n interfaceC25604n, final int i10) {
        final Concert concert2;
        String artworkBGColor;
        final InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
        final String str2 = str;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(111065139);
        int i11 = (c25613qMo31819i.mo31797C(concert) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16) | (c25613qMo31819i.mo31809O(str2) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            concert2 = concert;
        } else {
            LocalDateTime startLocalDateTime = concert.getStartLocalDateTime();
            if (startLocalDateTime == null) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC4280i2, str2, i10) { // from class: la.y1

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ InterfaceC4280i f65911b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ String f65912c;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            C20143B1.m26670b(this.f65910a, this.f65911b, this.f65912c, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            ZoneId zoneId = concert.getZoneId();
            if (zoneId == null) {
                C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a1 != null) {
                    c25550s0M31919a1.f87827d = new C6696V(concert, interfaceC4280i, str2, i10, 1);
                    return;
                }
                return;
            }
            concert2 = concert;
            MediaEntity venue = concert2.getVenue();
            MediaEntity artist = concert2.getArtist();
            C7017y c7017y = (artist == null || (artworkBGColor = artist.getArtworkBGColor()) == null) ? null : new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor)));
            Date dateFrom = Date.from(startLocalDateTime.atZone(zoneId).toInstant());
            String strM21478f = C17167h0.m21478f(concert2);
            String title = venue != null ? venue.getTitle() : null;
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            C19981l.m26522d(dateFrom);
            interfaceC4280i2 = interfaceC4280i;
            C19756V1.m26294a(interfaceC4280i2, str, strM21478f, title, C15501J.m19356t(context, dateFrom, zoneId), startLocalDateTime, artist != null ? artist.getImageUrl() : null, c7017y, artist != null ? artist.getImageAspectRatio() : 1.0f, C8365h.f29043a, null, C15582q0.m19468c(concert2), c25613qMo31819i, (i11 >> 3) & 126);
            str2 = str;
        }
        C25550S0 c25550s0M31919a2 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a2 != null) {
            c25550s0M31919a2.f87827d = new InterfaceC21237p(interfaceC4280i2, str2, i10) { // from class: la.z1

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4280i f65927b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f65928c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C20143B1.m26670b(this.f65926a, this.f65927b, this.f65928c, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m26671c(MediaEntity mediaEntity, InterfaceC4280i interfaceC4280i, C20704w c20704w, String str, C5046A c5046a, C5012i c5012i, C1550f c1550f, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        InterfaceC4280i interfaceC4280i2;
        C20704w c20704w2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2036795013);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
        } else {
            interfaceC4280i2 = interfaceC4280i;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            c20704w2 = c20704w;
            i11 |= c25613qMo31819i.mo31809O(c20704w2) ? 256 : 128;
        } else {
            c20704w2 = c20704w;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c5046a) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c5012i) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1550f) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            C6072i5 c6072i5M26675g = m26675g(mediaEntity, c25613qMo31819i, i11 & 14);
            String strM26672d = m26672d(context, mediaEntity, str, c5046a, C5054I.m7345a(c25613qMo31819i));
            String strM26673e = m26673e(context, mediaEntity, c5046a);
            c25613qMo31819i.mo31810P(1835713008);
            boolean z10 = (458752 & i11) == 131072;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C6074j0(c5012i, 7);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C7135h.m9632a(mediaEntity, interfaceC4280i2, strM26672d, strM26673e, c6072i5M26675g, c20704w2, (InterfaceC21233l) objMo31795A, c1550f, c25613qMo31819i, ((i11 << 6) & 234881024) | (i11 & 126) | ((i11 << 12) & 3670016));
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C20140A1(mediaEntity, interfaceC4280i, c20704w, str, c5046a, c5012i, c1550f, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m26672d(Context context, MediaEntity mediaEntity, String str, C5046A shelf, boolean z10) {
        EditorialNotes editorialNotes;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity2;
        List<String> list;
        C19981l.m26525g(context, "context");
        C19981l.m26525g(shelf, "shelf");
        if (mediaEntity instanceof Album) {
            Map<String, List<String>> map = shelf.f17180b;
            C19981l.m26525g(map, "<this>");
            List<String> list2 = map.get(Relationship.ALBUMS_RELATIONSHIP_KEY);
            if ((list2 == null || !list2.contains("artist-notes")) && ((list = map.get(Relationship.ALBUMS_RELATIONSHIP_KEY)) == null || !list.contains("short-editorial-notes"))) {
                C8543t c8543t = C19876d.f64268a;
                return C19876d.a.m26337e(context, mediaEntity);
            }
            if (z10) {
                return null;
            }
        } else {
            if (mediaEntity instanceof UploadedVideo) {
                Map<String, Relationship> relationships = mediaEntity.getRelationships();
                if (relationships == null || (relationship = relationships.get("curator")) == null || (entities = relationship.getEntities()) == null || (mediaEntity2 = (MediaEntity) C10075n.m14359S(entities)) == null) {
                    return null;
                }
                return mediaEntity2.getTitle();
            }
            if (mediaEntity instanceof MusicVideo) {
                C8543t c8543t2 = C19876d.f64268a;
                return C19876d.a.m26337e(context, mediaEntity);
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

    /* JADX INFO: renamed from: e */
    public static final String m26673e(Context context, MediaEntity mediaEntity, C5046A shelf) {
        EditorialNotes editorialNotes;
        EditorialNotes editorialNotes2;
        String str;
        Integer availableTrackCount;
        EditorialNotes editorialNotes3;
        C19981l.m26525g(shelf, "shelf");
        if (mediaEntity instanceof Album) {
            Map<String, List<String>> map = shelf.f17180b;
            C19981l.m26525g(map, "<this>");
            List<String> list = map.get(Relationship.ALBUMS_RELATIONSHIP_KEY);
            if (list == null || !list.contains("artist-notes")) {
                List<String> list2 = map.get(Relationship.ALBUMS_RELATIONSHIP_KEY);
                if (list2 == null || !list2.contains("short-editorial-notes")) {
                    Album album = (Album) mediaEntity;
                    Attributes attributes = album.getAttributes();
                    if (attributes != null && (availableTrackCount = attributes.getAvailableTrackCount()) != null) {
                        return context.getResources().getQuantityString(R.plurals.song_number_available, availableTrackCount.intValue(), availableTrackCount);
                    }
                    C8543t c8543t = C19876d.f64268a;
                    return C19876d.a.m26341i(context, album);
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
                return m26674f(attributes4 != null ? attributes4.getDurationInMilliseconds() : null);
            }
            if (mediaEntity instanceof MusicVideo) {
                Attributes attributes5 = mediaEntity.getAttributes();
                return m26674f(attributes5 != null ? attributes5.getDurationInMillis() : null);
            }
            if (mediaEntity instanceof RadioStation) {
                Attributes attributes6 = mediaEntity.getAttributes();
                if (attributes6 != null && (editorialNotes2 = attributes6.getEditorialNotes()) != null && (str = editorialNotes2.getShort()) != null) {
                    String str2 = C1708A.m2860Q(str) ? null : str;
                    if (str2 != null) {
                        return str2;
                    }
                }
                String string = context.getString(((RadioStation) mediaEntity).isVideo() ? R.string.station : R.string.radio_station);
                C19981l.m26524f(string, "getString(...)");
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

    /* JADX INFO: renamed from: f */
    public static final String m26674f(Long l) {
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        return C0433a.m808d((int) (jLongValue / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)), new StringBuilder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static final C6072i5 m26675g(MediaEntity mediaEntity, InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-125480435);
        if (!(mediaEntity instanceof Playlist) && !(mediaEntity instanceof Album) && !(mediaEntity instanceof MusicVideo) && !(mediaEntity instanceof Movie)) {
            interfaceC25604n.mo31804J();
            return null;
        }
        Object[] objArr = {mediaEntity.getId()};
        interfaceC25604n.mo31810P(314343713);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = new C9894o(3);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n, 48);
        interfaceC25604n.mo31810P(314359491);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj) {
            AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
            AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
            try {
                int iIntValue = ((Number) interfaceC25623t0.getValue()).intValue();
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                objMo31795A2 = Integer.valueOf(iIntValue);
                interfaceC25604n.mo31830t(objMo31795A2);
            } catch (Throwable th2) {
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                throw th2;
            }
        }
        int iIntValue2 = ((Number) objMo31795A2).intValue();
        interfaceC25604n.mo31804J();
        C6072i5 c6072i5M29832l = C23512a.m29832l(mediaEntity, iIntValue2, interfaceC25604n, (i10 & 14) | C13449BR.textColorOverride, 0);
        String id2 = mediaEntity.getId();
        interfaceC25604n.mo31810P(314380788);
        boolean zMo31809O = interfaceC25604n.mo31809O(c6072i5M29832l) | interfaceC25604n.mo31809O(interfaceC25623t0);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A3 == obj) {
            objMo31795A3 = new a(c6072i5M29832l, interfaceC25623t0, null);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31753f(c6072i5M29832l, id2, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
        interfaceC25604n.mo31804J();
        return c6072i5M29832l;
    }
}
