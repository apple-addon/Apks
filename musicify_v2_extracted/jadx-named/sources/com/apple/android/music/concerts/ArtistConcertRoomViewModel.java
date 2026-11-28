package com.apple.android.music.concerts;

import ai.C8541r;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9165e0;
import bi.C10075n;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p355Qj.C4870j;
import p355Qj.C4877m0;
import p355Qj.C4900y;
import p355Qj.C4902z;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p710j8.C19328B;
import p710j8.C19336J;
import p710j8.C19351n;
import p710j8.C19358u;
import p712ja.C19458r;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001cB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;", "Landroidx/lifecycle/b0;", "", ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, "Lj8/u;", "dataSource", "<init>", "(Ljava/lang/String;Lj8/u;)V", "Ljava/lang/String;", "LPj/h;", "", "loadPage", "LPj/h;", "shareUrl", "getShareUrl", "()Ljava/lang/String;", "setShareUrl", "(Ljava/lang/String;)V", "LQj/x0;", "Lcom/apple/android/music/concerts/c;", "uiState", "LQj/x0;", "getUiState", "()LQj/x0;", "getUiState$annotations", "()V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ArtistConcertRoomViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private static final String TAG = "ArtistConcertRoomViewModel";
    private final String artistId;
    private final InterfaceC4682h<Unit> loadPage;
    private String shareUrl;
    private final InterfaceC4899x0<InterfaceC12256c> uiState;

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ArtistConcertRoomViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12187b implements C9165e0.c {

        /* JADX INFO: renamed from: a */
        public final String f43916a;

        public C12187b(String str) {
            this.f43916a = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: a */
        public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
            return new ArtistConcertRoomViewModel(this.f43916a, null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ArtistConcertRoomViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ArtistConcertRoomViewModel$special$$inlined$flatMapLatest$1", m24904f = "ArtistConcertRoomViewModel.kt", m24905l = {192, 189}, m24906m = "invokeSuspend")
    public static final class C12188c extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC12256c>, Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43917a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43918b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43919c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19358u f43920d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ArtistConcertRoomViewModel f43921e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12188c(Continuation continuation, C19358u c19358u, ArtistConcertRoomViewModel artistConcertRoomViewModel) {
            super(3, continuation);
            this.f43920d = c19358u;
            this.f43921e = artistConcertRoomViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC12256c> interfaceC4866h, Unit unit, Continuation<? super Unit> continuation) {
            C12188c c12188c = new C12188c(continuation, this.f43920d, this.f43921e);
            c12188c.f43918b = interfaceC4866h;
            c12188c.f43919c = unit;
            return c12188c.invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
        
            if (com.apple.android.music.library3.C12947Q0.m16687q(r1, r5, r7) == r0) goto L23;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2, types: [Qj.h] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r1v9 */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC4864g c4870j;
            ?? r10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            ?? r11 = this.f43917a;
            try {
                if (r11 != 0) {
                    if (r11 == 1) {
                        InterfaceC4866h interfaceC4866h = this.f43918b;
                        C8541r.m11034b(obj);
                        r11 = interfaceC4866h;
                    } else {
                        if (r11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                }
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h2 = this.f43918b;
                this.f43918b = interfaceC4866h2;
                this.f43917a = 1;
                obj = C19458r.m25807a(this);
                r11 = interfaceC4866h2;
                if (obj == enumC18475a) {
                }
                return enumC18475a;
                String strM25651f = C19336J.m25651f((C19328B) obj);
                ArtistConcertRoomViewModel artistConcertRoomViewModel = this.f43921e;
                C4877m0 c4877m0 = new C4877m0(new C19351n(artistConcertRoomViewModel.artistId, strM25651f, null));
                C7858c c7858c = C4087Y.f13770a;
                c4870j = new C4902z(C12947Q0.m16665C(C12947Q0.m16696z(c4877m0, ExecutorC7857b.f26834b), artistConcertRoomViewModel.new C12190e(null)), new C12191f(3, null));
                r10 = r11;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Throwable unused) {
                c4870j = new C4870j(new InterfaceC12256c.a(null));
                r10 = r11;
            }
            this.f43918b = null;
            this.f43917a = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ArtistConcertRoomViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ArtistConcertRoomViewModel$uiState$1", m24904f = "ArtistConcertRoomViewModel.kt", m24905l = {37}, m24906m = "invokeSuspend")
    public static final class C12189d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43922a;

        public C12189d(Continuation<? super C12189d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistConcertRoomViewModel.this.new C12189d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Unit> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12189d) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43922a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = ArtistConcertRoomViewModel.this.loadPage;
                Unit unit = Unit.f64582a;
                this.f43922a = 1;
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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ArtistConcertRoomViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ArtistConcertRoomViewModel$uiState$2$1", m24904f = "ArtistConcertRoomViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12190e extends AbstractC18781i implements InterfaceC21237p<MediaApiResponse, Continuation<? super InterfaceC12256c>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f43924a;

        public C12190e(Continuation<? super C12190e> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12190e c12190e = ArtistConcertRoomViewModel.this.new C12190e(continuation);
            c12190e.f43924a = obj;
            return c12190e;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super InterfaceC12256c> continuation) {
            return ((C12190e) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Error[] errors;
            Error[] errors2;
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f43924a;
            List listM14379m0 = null;
            listM14379m0 = null;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
            if (mediaApiResponse != null && (((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0) && mediaEntity != null)) {
                Attributes attributes = mediaEntity.getAttributes();
                ArtistConcertRoomViewModel.this.setShareUrl(attributes != null ? attributes.getUrl() : null);
                return new InterfaceC12256c.c(mediaEntity);
            }
            if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
                listM14379m0 = C10075n.m14379m0(errors);
            }
            return new InterfaceC12256c.a(listM14379m0);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ArtistConcertRoomViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ArtistConcertRoomViewModel$uiState$2$2", m24904f = "ArtistConcertRoomViewModel.kt", m24905l = {72}, m24906m = "invokeSuspend")
    public static final class C12191f extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC12256c>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43926a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43927b;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC12256c> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C12191f c12191f = new C12191f(3, continuation);
            c12191f.f43927b = interfaceC4866h;
            return c12191f.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43926a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43927b;
                InterfaceC12256c.a aVar = new InterfaceC12256c.a(null);
                this.f43926a = 1;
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

    public /* synthetic */ ArtistConcertRoomViewModel(String str, C19358u c19358u, int i10, C19976g c19976g) {
        this(str, (i10 & 2) != 0 ? new C19358u() : c19358u);
    }

    public final String getShareUrl() {
        return this.shareUrl;
    }

    public final InterfaceC4899x0<InterfaceC12256c> getUiState() {
        return this.uiState;
    }

    public final void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public ArtistConcertRoomViewModel(String str, C19358u dataSource) {
        C19981l.m26525g(dataSource, "dataSource");
        this.artistId = str;
        C4677c c4677cM6971a = C4685k.m6971a(-1, 6, null);
        this.loadPage = c4677cM6971a;
        this.uiState = C12947Q0.m16667E(C12947Q0.m16670H(new C4900y(C12947Q0.m16666D(c4677cM6971a), new C12189d(null)), new C12188c(null, dataSource, this)), C9161c0.m12808a(this), InterfaceC4893u0.a.m7129a(2), new InterfaceC12256c.b(str));
    }

    public static /* synthetic */ void getUiState$annotations() {
    }
}
