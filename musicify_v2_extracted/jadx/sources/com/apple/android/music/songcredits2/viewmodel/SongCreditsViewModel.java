package com.apple.android.music.songcredits2.viewmodel;

import F3.m;
import Nj.Y;
import Pj.h;
import Qj.C1849y;
import Qj.C1850z;
import Qj.InterfaceC1833h;
import Qj.m0;
import Qj.u0;
import Qj.x0;
import Rj.k;
import V0.C2558y;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.e0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.library3.Q0;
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
import com.apple.android.music.utils.F;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.n;
import p150gi.i;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001cB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;", "Landroidx/lifecycle/b0;", "", ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, "Lgb/b;", "dataSource", "<init>", "(Ljava/lang/String;Lgb/b;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSongCreditsData", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Ljava/lang/String;", "LPj/h;", "", "loadPage", "LPj/h;", "songCredits", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LQj/x0;", "Lcom/apple/android/music/songcredits2/viewmodel/a;", "songCreditsUiState", "LQj/x0;", "getSongCreditsUiState", "()LQj/x0;", "getSongCreditsUiState$annotations", "()V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SongCreditsViewModel extends b0 {
    public static final int $stable = 8;
    private static final String TAG = "SongCreditsViewModel";
    private final h<Unit> loadPage;
    private MediaEntity songCredits;
    private final x0<a> songCreditsUiState;
    private final String songId;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f50535a;

        public b(String str) {
            this.f50535a = str;
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends b0> T a(Class<T> cls) {
            return new SongCreditsViewModel(this.f50535a, null, 2, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$songCreditsUiState$1", f = "SongCreditsViewModel.kt", l = {65}, m = "invokeSuspend")
    public static final class c extends i implements p<InterfaceC1833h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50536a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SongCreditsViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Unit> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50536a;
            if (i10 == 0) {
                r.b(obj);
                h hVar = SongCreditsViewModel.this.loadPage;
                Unit unit = Unit.f62964a;
                this.f50536a = 1;
                if (hVar.I(unit, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$songCreditsUiState$2$1", f = "SongCreditsViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class d extends i implements p<MediaApiResponse, Continuation<? super a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f50538a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = SongCreditsViewModel.this.new d(continuation);
            dVar.f50538a = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super a> continuation) {
            return ((d) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v0, types: [com.apple.android.music.mediaapi.models.MediaEntity] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Error[] errors;
            Error[] errors2;
            String stringForDisplay;
            Title title;
            ArrayList arrayList;
            ArrayList arrayList2;
            C2558y c2558y;
            String[] roleNames;
            Relationship relationship;
            MediaEntity[] entities;
            Relationship relationship2;
            MediaEntity[] entities2;
            Boolean hasLyrics;
            Relationship relationship3;
            MediaEntity[] entities3;
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f50538a;
            String str = null;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) n.S(data);
            if (mediaApiResponse == null || (!((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0) || mediaEntity == null)) {
                return new a.C0611a((mediaApiResponse == null || (errors = mediaApiResponse.getErrors()) == null) ? null : n.m0(errors));
            }
            String imageUrl = mediaEntity.getImageUrl();
            String artworkBGColor = mediaEntity.getArtworkBGColor();
            C2558y c2558y2 = artworkBGColor != null ? new C2558y(m.c(F.o(artworkBGColor))) : null;
            String title2 = mediaEntity.getTitle();
            String subtitle = mediaEntity.getSubtitle();
            Attributes attributes = mediaEntity.getAttributes();
            String albumName = attributes != null ? attributes.getAlbumName() : null;
            Attributes attributes2 = mediaEntity.getAttributes();
            p183ib.d dVar = new p183ib.d(imageUrl, c2558y2, title2, subtitle, albumName, attributes2 != null ? attributes2.getReleaseDate() : null);
            Map<String, Relationship> relationships = mediaEntity.getRelationships();
            List<MediaEntity> listM0 = (relationships == null || (relationship3 = relationships.get(Relationship.CREDITS_RELATIONSHIP_KEY)) == null || (entities3 = relationship3.getEntities()) == null) ? null : n.m0(entities3);
            Attributes attributes3 = mediaEntity.getAttributes();
            boolean zBooleanValue = (attributes3 == null || (hasLyrics = attributes3.getHasLyrics()) == null) ? false : hasLyrics.booleanValue();
            Attributes attributes4 = mediaEntity.getAttributes();
            Integer audioTraits = attributes4 != null ? attributes4.getAudioTraits() : null;
            Attributes attributes5 = mediaEntity.getAttributes();
            AiTrait[] aiTraits = attributes5 != null ? attributes5.getAiTraits() : null;
            String id2 = mediaEntity.getId();
            if (id2 == null) {
                return new a.C0611a(null);
            }
            SongCreditsViewModel.this.songCredits = mediaEntity;
            ArrayList arrayList3 = new ArrayList();
            if (listM0 != null) {
                for (MediaEntity mediaEntity2 : listM0) {
                    Attributes attributes6 = mediaEntity2.getAttributes();
                    if (attributes6 == null || (stringForDisplay = attributes6.getTitleInTitleCase()) == null) {
                        Attributes attributes7 = mediaEntity2.getAttributes();
                        stringForDisplay = (attributes7 == null || (title = attributes7.getTitle()) == null) ? str : title.getStringForDisplay();
                    }
                    Map<String, Relationship> relationships2 = mediaEntity2.getRelationships();
                    Object objM0 = (relationships2 == null || (relationship2 = relationships2.get(Relationship.CREDIT_ARTISTS_RELATIONSHIP_KEY)) == null || (entities2 = relationship2.getEntities()) == null) ? str : n.m0(entities2);
                    if (objM0 != null) {
                        Iterable<MediaEntity> iterable = (Iterable) objM0;
                        arrayList = new ArrayList(p042bi.p.A(iterable, 10));
                        for (MediaEntity mediaEntity3 : iterable) {
                            Map<String, Relationship> relationships3 = mediaEntity3.getRelationships();
                            Object obj2 = (relationships3 == null || (relationship = relationships3.get(Relationship.ARTISTS_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? str : (MediaEntity) n.S(entities);
                            ArrayList arrayList4 = arrayList;
                            String id3 = mediaEntity3.getId();
                            ?? r15 = obj2;
                            String imageUrl2 = mediaEntity3.getImageUrl();
                            String artworkBGColor2 = mediaEntity3.getArtworkBGColor();
                            if (artworkBGColor2 != null) {
                                c2558y = new C2558y(m.c(F.o(artworkBGColor2)));
                                arrayList2 = arrayList4;
                            } else {
                                arrayList2 = arrayList4;
                                c2558y = null;
                            }
                            String title3 = mediaEntity3.getTitle();
                            CreditArtist creditArtist = mediaEntity3 instanceof CreditArtist ? (CreditArtist) mediaEntity3 : null;
                            String strB0 = (creditArtist == null || (roleNames = creditArtist.getRoleNames()) == null) ? null : n.b0(roleNames, ", ", null, null, null, 62);
                            String str2 = stringForDisplay;
                            arrayList2.add(new ib.b.c(id3, r15, id2, imageUrl2, c2558y, title3, strB0));
                            arrayList = arrayList2;
                            stringForDisplay = str2;
                            audioTraits = audioTraits;
                            str = null;
                        }
                    } else {
                        arrayList = null;
                    }
                    Integer num = audioTraits;
                    arrayList3.add(new p183ib.c(stringForDisplay, arrayList, null));
                    audioTraits = num;
                    str = null;
                }
            }
            Integer num2 = audioTraits;
            if (num2 != null) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                String string = AppleMusicApplication.a.a().getString(R.string.audio_quality_section_title);
                ArrayList arrayList5 = new ArrayList();
                if (AudioDeviceCapabilities.a(num2, AudioCapability.HiResLossless)) {
                    arrayList5.add(new p183ib.b.C0706b(R.drawable.songcredits_lossless, R.string.player_hi_res_lossless_indicator, R.string.product_header_hi_res_lossless_source_message_for_credit));
                } else if (AudioDeviceCapabilities.a(num2, AudioCapability.Lossless)) {
                    arrayList5.add(new p183ib.b.C0706b(R.drawable.songcredits_lossless, R.string.player_lossless_indicator, R.string.product_header_lossless_source_message_for_credits));
                }
                if (AudioDeviceCapabilities.a(num2, AudioCapability.DolbyAtmos)) {
                    arrayList5.add(new p183ib.b.C0706b(R.drawable.songcredits_dolby, R.string.product_header_dolby_atmos_title, R.string.product_header_dolby_atmos_source_message));
                } else if (AudioDeviceCapabilities.a(num2, AudioCapability.Surround)) {
                    arrayList5.add(new p183ib.b.C0706b(R.drawable.songcredits_dolby, R.string.product_header_dolby_surround_title, R.string.product_header_dolby_surround_source_message));
                }
                arrayList3.add(new p183ib.c(string, arrayList5, null));
            }
            if (aiTraits != null && aiTraits.length != 0) {
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                String string2 = AppleMusicApplication.a.a().getString(R.string.ai_traits_section_title);
                String string3 = AppleMusicApplication.a.a().getString(R.string.ai_traits_section_subtitle);
                ArrayList arrayList6 = new ArrayList(aiTraits.length);
                for (AiTrait aiTrait : aiTraits) {
                    arrayList6.add(new ib.b.a(aiTrait.getKind(), aiTrait.getName(), aiTrait.getDescription()));
                }
                arrayList3.add(new p183ib.c(string2, arrayList6, string3));
            }
            return new a.c(dVar, zBooleanValue, arrayList3, id2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$songCreditsUiState$3", f = "SongCreditsViewModel.kt", l = {108}, m = "invokeSuspend")
    public static final class e extends i implements q<InterfaceC1833h<? super a>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f50541b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Throwable f50542c;

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super a> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            e eVar = new e(3, continuation);
            eVar.f50541b = interfaceC1833h;
            eVar.f50542c = th2;
            return eVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50540a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f50541b;
                this.f50542c.printStackTrace();
                a.C0611a c0611a = new a.C0611a(null);
                this.f50541b = null;
                this.f50540a = 1;
                if (interfaceC1833h.emit(c0611a, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$special$$inlined$flatMapLatest$1", f = "SongCreditsViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class f extends i implements q<InterfaceC1833h<? super a>, Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f50544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f50545c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p143gb.b f50546d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ SongCreditsViewModel f50547e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Continuation continuation, p143gb.b bVar, SongCreditsViewModel songCreditsViewModel) {
            super(3, continuation);
            this.f50546d = bVar;
            this.f50547e = songCreditsViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super a> interfaceC1833h, Unit unit, Continuation<? super Unit> continuation) {
            f fVar = new f(continuation, this.f50546d, this.f50547e);
            fVar.f50544b = interfaceC1833h;
            fVar.f50545c = unit;
            return fVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50543a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f50544b;
                SongCreditsViewModel songCreditsViewModel = this.f50547e;
                m0 m0Var = new m0(new p143gb.a(songCreditsViewModel.songId, null));
                Xj.c cVar = Y.f13596a;
                k kVarC = Q0.C(Q0.z(m0Var, Xj.b.f26480b), songCreditsViewModel.new d(null));
                this.f50543a = 1;
                if (Q0.q(interfaceC1833h, kVarC, this) == aVar) {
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

    public SongCreditsViewModel(String str, p143gb.b bVar, int i10, C5263g c5263g) {
        this(str, (i10 & 2) != 0 ? new p143gb.b() : bVar);
    }

    /* JADX INFO: renamed from: getSongCreditsData, reason: from getter */
    public final MediaEntity getSongCredits() {
        return this.songCredits;
    }

    public final x0<a> getSongCreditsUiState() {
        return this.songCreditsUiState;
    }

    public SongCreditsViewModel(String str, p143gb.b dataSource) {
        l.g(dataSource, "dataSource");
        this.songId = str;
        Pj.c cVarA = Pj.k.a(-1, 6, null);
        this.loadPage = cVarA;
        this.songCreditsUiState = Q0.E(new C1850z(Q0.H(new C1849y(Q0.D(cVarA), new c(null)), new f(null, dataSource, this)), new e(3, null)), c0.a(this), u0.a.a(2), a.b.f50549a);
    }

    public static /* synthetic */ void getSongCreditsUiState$annotations() {
    }
}
