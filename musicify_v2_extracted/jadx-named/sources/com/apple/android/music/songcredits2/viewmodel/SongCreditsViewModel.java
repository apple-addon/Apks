package com.apple.android.music.songcredits2.viewmodel;

import ai.C8541r;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9165e0;
import bi.C10075n;
import bi.C10077p;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.CreditArtist;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AiTrait;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.util.AudioDeviceCapabilities;
import com.apple.android.music.utils.C15493F;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gb.C18710a;
import gb.C18711b;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p292Nj.C4087Y;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p355Qj.C4877m0;
import p355Qj.C4900y;
import p355Qj.C4902z;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p376Rj.C5496k;
import p438V0.C7017y;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p693ib.C19135c;
import p693ib.C19136d;
import p693ib.InterfaceC19134b;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001cB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;", "Landroidx/lifecycle/b0;", "", ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, "Lgb/b;", "dataSource", "<init>", "(Ljava/lang/String;Lgb/b;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSongCreditsData", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Ljava/lang/String;", "LPj/h;", "", "loadPage", "LPj/h;", "songCredits", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LQj/x0;", "Lcom/apple/android/music/songcredits2/viewmodel/a;", "songCreditsUiState", "LQj/x0;", "getSongCreditsUiState", "()LQj/x0;", "getSongCreditsUiState$annotations", "()V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SongCreditsViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private static final String TAG = "SongCreditsViewModel";
    private final InterfaceC4682h<Unit> loadPage;
    private MediaEntity songCredits;
    private final InterfaceC4899x0<InterfaceC15323a> songCreditsUiState;
    private final String songId;

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15318b implements C9165e0.c {

        /* JADX INFO: renamed from: a */
        public final String f51906a;

        public C15318b(String str) {
            this.f51906a = str;
        }

        @Override // androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: a */
        public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
            return new SongCreditsViewModel(this.f51906a, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$songCreditsUiState$1", m24904f = "SongCreditsViewModel.kt", m24905l = {65}, m24906m = "invokeSuspend")
    public static final class C15319c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51907a;

        public C15319c(Continuation<? super C15319c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SongCreditsViewModel.this.new C15319c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Unit> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C15319c) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51907a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = SongCreditsViewModel.this.loadPage;
                Unit unit = Unit.f64582a;
                this.f51907a = 1;
                if (interfaceC4682h.mo6942I(unit, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$songCreditsUiState$2$1", m24904f = "SongCreditsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C15320d extends AbstractC18781i implements InterfaceC21237p<MediaApiResponse, Continuation<? super InterfaceC15323a>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f51909a;

        public C15320d(Continuation<? super C15320d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15320d c15320d = SongCreditsViewModel.this.new C15320d(continuation);
            c15320d.f51909a = obj;
            return c15320d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super InterfaceC15323a> continuation) {
            return ((C15320d) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v0, types: [com.apple.android.music.mediaapi.models.MediaEntity] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Error[] errors;
            Error[] errors2;
            String stringForDisplay;
            Title title;
            ArrayList arrayList;
            ArrayList arrayList2;
            C7017y c7017y;
            String[] roleNames;
            Relationship relationship;
            MediaEntity[] entities;
            Relationship relationship2;
            MediaEntity[] entities2;
            Boolean hasLyrics;
            Relationship relationship3;
            MediaEntity[] entities3;
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f51909a;
            String str = null;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
            if (mediaApiResponse == null || (!((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0) || mediaEntity == null)) {
                return new InterfaceC15323a.a((mediaApiResponse == null || (errors = mediaApiResponse.getErrors()) == null) ? null : C10075n.m14379m0(errors));
            }
            String imageUrl = mediaEntity.getImageUrl();
            String artworkBGColor = mediaEntity.getArtworkBGColor();
            C7017y c7017y2 = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
            String title2 = mediaEntity.getTitle();
            String subtitle = mediaEntity.getSubtitle();
            Attributes attributes = mediaEntity.getAttributes();
            String albumName = attributes != null ? attributes.getAlbumName() : null;
            Attributes attributes2 = mediaEntity.getAttributes();
            C19136d c19136d = new C19136d(imageUrl, c7017y2, title2, subtitle, albumName, attributes2 != null ? attributes2.getReleaseDate() : null);
            Map<String, Relationship> relationships = mediaEntity.getRelationships();
            List<MediaEntity> listM14379m0 = (relationships == null || (relationship3 = relationships.get(Relationship.CREDITS_RELATIONSHIP_KEY)) == null || (entities3 = relationship3.getEntities()) == null) ? null : C10075n.m14379m0(entities3);
            Attributes attributes3 = mediaEntity.getAttributes();
            boolean zBooleanValue = (attributes3 == null || (hasLyrics = attributes3.getHasLyrics()) == null) ? false : hasLyrics.booleanValue();
            Attributes attributes4 = mediaEntity.getAttributes();
            Integer audioTraits = attributes4 != null ? attributes4.getAudioTraits() : null;
            Attributes attributes5 = mediaEntity.getAttributes();
            AiTrait[] aiTraits = attributes5 != null ? attributes5.getAiTraits() : null;
            String id2 = mediaEntity.getId();
            if (id2 == null) {
                return new InterfaceC15323a.a(null);
            }
            SongCreditsViewModel.this.songCredits = mediaEntity;
            ArrayList arrayList3 = new ArrayList();
            if (listM14379m0 != null) {
                for (MediaEntity mediaEntity2 : listM14379m0) {
                    Attributes attributes6 = mediaEntity2.getAttributes();
                    if (attributes6 == null || (stringForDisplay = attributes6.getTitleInTitleCase()) == null) {
                        Attributes attributes7 = mediaEntity2.getAttributes();
                        stringForDisplay = (attributes7 == null || (title = attributes7.getTitle()) == null) ? str : title.getStringForDisplay();
                    }
                    Map<String, Relationship> relationships2 = mediaEntity2.getRelationships();
                    Object objM14379m0 = (relationships2 == null || (relationship2 = relationships2.get(Relationship.CREDIT_ARTISTS_RELATIONSHIP_KEY)) == null || (entities2 = relationship2.getEntities()) == null) ? str : C10075n.m14379m0(entities2);
                    if (objM14379m0 != null) {
                        Iterable<MediaEntity> iterable = (Iterable) objM14379m0;
                        arrayList = new ArrayList(C10077p.m14397A(iterable, 10));
                        for (MediaEntity mediaEntity3 : iterable) {
                            Map<String, Relationship> relationships3 = mediaEntity3.getRelationships();
                            Object obj2 = (relationships3 == null || (relationship = relationships3.get(Relationship.ARTISTS_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? str : (MediaEntity) C10075n.m14359S(entities);
                            ArrayList arrayList4 = arrayList;
                            String id3 = mediaEntity3.getId();
                            ?? r15 = obj2;
                            String imageUrl2 = mediaEntity3.getImageUrl();
                            String artworkBGColor2 = mediaEntity3.getArtworkBGColor();
                            if (artworkBGColor2 != null) {
                                c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor2)));
                                arrayList2 = arrayList4;
                            } else {
                                arrayList2 = arrayList4;
                                c7017y = null;
                            }
                            String title3 = mediaEntity3.getTitle();
                            CreditArtist creditArtist = mediaEntity3 instanceof CreditArtist ? (CreditArtist) mediaEntity3 : null;
                            String strM14368b0 = (creditArtist == null || (roleNames = creditArtist.getRoleNames()) == null) ? null : C10075n.m14368b0(roleNames, ", ", null, null, null, 62);
                            String str2 = stringForDisplay;
                            arrayList2.add(new InterfaceC19134b.c(id3, r15, id2, imageUrl2, c7017y, title3, strM14368b0));
                            arrayList = arrayList2;
                            stringForDisplay = str2;
                            audioTraits = audioTraits;
                            str = null;
                        }
                    } else {
                        arrayList = null;
                    }
                    Integer num = audioTraits;
                    arrayList3.add(new C19135c(stringForDisplay, arrayList, null));
                    audioTraits = num;
                    str = null;
                }
            }
            Integer num2 = audioTraits;
            if (num2 != null) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                String string = AppleMusicApplication.C10541a.m15193a().getString(R.string.audio_quality_section_title);
                ArrayList arrayList5 = new ArrayList();
                if (AudioDeviceCapabilities.m19267a(num2, AudioCapability.HiResLossless)) {
                    arrayList5.add(new InterfaceC19134b.b(R.drawable.songcredits_lossless, R.string.player_hi_res_lossless_indicator, R.string.product_header_hi_res_lossless_source_message_for_credit));
                } else if (AudioDeviceCapabilities.m19267a(num2, AudioCapability.Lossless)) {
                    arrayList5.add(new InterfaceC19134b.b(R.drawable.songcredits_lossless, R.string.player_lossless_indicator, R.string.product_header_lossless_source_message_for_credits));
                }
                if (AudioDeviceCapabilities.m19267a(num2, AudioCapability.DolbyAtmos)) {
                    arrayList5.add(new InterfaceC19134b.b(R.drawable.songcredits_dolby, R.string.product_header_dolby_atmos_title, R.string.product_header_dolby_atmos_source_message));
                } else if (AudioDeviceCapabilities.m19267a(num2, AudioCapability.Surround)) {
                    arrayList5.add(new InterfaceC19134b.b(R.drawable.songcredits_dolby, R.string.product_header_dolby_surround_title, R.string.product_header_dolby_surround_source_message));
                }
                arrayList3.add(new C19135c(string, arrayList5, null));
            }
            if (aiTraits != null && aiTraits.length != 0) {
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                String string2 = AppleMusicApplication.C10541a.m15193a().getString(R.string.ai_traits_section_title);
                String string3 = AppleMusicApplication.C10541a.m15193a().getString(R.string.ai_traits_section_subtitle);
                ArrayList arrayList6 = new ArrayList(aiTraits.length);
                for (AiTrait aiTrait : aiTraits) {
                    arrayList6.add(new InterfaceC19134b.a(aiTrait.getKind(), aiTrait.getName(), aiTrait.getDescription()));
                }
                arrayList3.add(new C19135c(string2, arrayList6, string3));
            }
            return new InterfaceC15323a.c(c19136d, zBooleanValue, arrayList3, id2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$songCreditsUiState$3", m24904f = "SongCreditsViewModel.kt", m24905l = {108}, m24906m = "invokeSuspend")
    public static final class C15321e extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC15323a>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51911a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f51912b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Throwable f51913c;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC15323a> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C15321e c15321e = new C15321e(3, continuation);
            c15321e.f51912b = interfaceC4866h;
            c15321e.f51913c = th2;
            return c15321e.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51911a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f51912b;
                this.f51913c.printStackTrace();
                InterfaceC15323a.a aVar = new InterfaceC15323a.a(null);
                this.f51912b = null;
                this.f51911a = 1;
                if (interfaceC4866h.emit(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$special$$inlined$flatMapLatest$1", m24904f = "SongCreditsViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C15322f extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC15323a>, Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51914a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f51915b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f51916c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C18711b f51917d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SongCreditsViewModel f51918e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15322f(Continuation continuation, C18711b c18711b, SongCreditsViewModel songCreditsViewModel) {
            super(3, continuation);
            this.f51917d = c18711b;
            this.f51918e = songCreditsViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC15323a> interfaceC4866h, Unit unit, Continuation<? super Unit> continuation) {
            C15322f c15322f = new C15322f(continuation, this.f51917d, this.f51918e);
            c15322f.f51915b = interfaceC4866h;
            c15322f.f51916c = unit;
            return c15322f.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51914a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f51915b;
                SongCreditsViewModel songCreditsViewModel = this.f51918e;
                C4877m0 c4877m0 = new C4877m0(new C18710a(songCreditsViewModel.songId, null));
                C7858c c7858c = C4087Y.f13770a;
                C5496k c5496kM16665C = C12947Q0.m16665C(C12947Q0.m16696z(c4877m0, ExecutorC7857b.f26834b), songCreditsViewModel.new C15320d(null));
                this.f51914a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c5496kM16665C, this) == enumC18475a) {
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

    public SongCreditsViewModel(String str, C18711b c18711b, int i10, C19976g c19976g) {
        this(str, (i10 & 2) != 0 ? new C18711b() : c18711b);
    }

    /* JADX INFO: renamed from: getSongCreditsData, reason: from getter */
    public final MediaEntity getSongCredits() {
        return this.songCredits;
    }

    public final InterfaceC4899x0<InterfaceC15323a> getSongCreditsUiState() {
        return this.songCreditsUiState;
    }

    public SongCreditsViewModel(String str, C18711b dataSource) {
        C19981l.m26525g(dataSource, "dataSource");
        this.songId = str;
        C4677c c4677cM6971a = C4685k.m6971a(-1, 6, null);
        this.loadPage = c4677cM6971a;
        this.songCreditsUiState = C12947Q0.m16667E(new C4902z(C12947Q0.m16670H(new C4900y(C12947Q0.m16666D(c4677cM6971a), new C15319c(null)), new C15322f(null, dataSource, this)), new C15321e(3, null)), C9161c0.m12808a(this), InterfaceC4893u0.a.m7129a(2), InterfaceC15323a.b.f51920a);
    }

    public static /* synthetic */ void getSongCreditsUiState$annotations() {
    }
}
