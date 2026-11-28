package com.apple.android.music.concerts;

import Qj.C1849y;
import Qj.InterfaceC1833h;
import Qj.u0;
import Qj.x0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.e0;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001cB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;", "Landroidx/lifecycle/b0;", "", ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, "Lj8/u;", "dataSource", "<init>", "(Ljava/lang/String;Lj8/u;)V", "Ljava/lang/String;", "LPj/h;", "", "loadPage", "LPj/h;", "shareUrl", "getShareUrl", "()Ljava/lang/String;", "setShareUrl", "(Ljava/lang/String;)V", "LQj/x0;", "Lcom/apple/android/music/concerts/c;", "uiState", "LQj/x0;", "getUiState", "()LQj/x0;", "getUiState$annotations", "()V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtistConcertRoomViewModel extends b0 {
    public static final int $stable = 8;
    private static final String TAG = "ArtistConcertRoomViewModel";
    private final String artistId;
    private final Pj.h<Unit> loadPage;
    private String shareUrl;
    private final x0<com.apple.android.music.concerts.c> uiState;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f42709a;

        public b(String str) {
            this.f42709a = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.e0.c
        public final <T extends b0> T a(Class<T> cls) {
            return new ArtistConcertRoomViewModel(this.f42709a, null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ArtistConcertRoomViewModel$special$$inlined$flatMapLatest$1", f = "ArtistConcertRoomViewModel.kt", l = {192, 189}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.q<InterfaceC1833h<? super com.apple.android.music.concerts.c>, Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42712c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p200j8.u f42713d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ArtistConcertRoomViewModel f42714e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Continuation continuation, p200j8.u uVar, ArtistConcertRoomViewModel artistConcertRoomViewModel) {
            super(3, continuation);
            this.f42713d = uVar;
            this.f42714e = artistConcertRoomViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super com.apple.android.music.concerts.c> interfaceC1833h, Unit unit, Continuation<? super Unit> continuation) {
            c cVar = new c(continuation, this.f42713d, this.f42714e);
            cVar.f42711b = interfaceC1833h;
            cVar.f42712c = unit;
            return cVar.invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
        
            if (com.apple.android.music.library3.Q0.q(r1, r5, r7) == r0) goto L23;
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
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f42710a
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                p020ai.r.b(r8)
                goto L7d
            L11:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L19:
                Qj.h r1 = r7.f42711b
                p020ai.r.b(r8)     // Catch: java.util.concurrent.CancellationException -> L66 java.lang.Throwable -> L68
                goto L33
            L1f:
                p020ai.r.b(r8)
                Qj.h r1 = r7.f42711b
                java.lang.Object r8 = r7.f42712c
                kotlin.Unit r8 = (kotlin.Unit) r8
                r7.f42711b = r1     // Catch: java.util.concurrent.CancellationException -> L66 java.lang.Throwable -> L68
                r7.f42710a = r3     // Catch: java.util.concurrent.CancellationException -> L66 java.lang.Throwable -> L68
                java.lang.Object r8 = p202ja.r.a(r7)     // Catch: java.util.concurrent.CancellationException -> L66 java.lang.Throwable -> L68
                if (r8 != r0) goto L33
                goto L7c
            L33:
                j8.B r8 = (p200j8.B) r8     // Catch: java.util.concurrent.CancellationException -> L66 java.lang.Throwable -> L68
                java.lang.String r8 = p200j8.J.f(r8)     // Catch: java.util.concurrent.CancellationException -> L66 java.lang.Throwable -> L68
                com.apple.android.music.concerts.ArtistConcertRoomViewModel r3 = r7.f42714e
                java.lang.String r5 = com.apple.android.music.concerts.ArtistConcertRoomViewModel.access$getArtistId$p(r3)
                j8.n r6 = new j8.n
                r6.<init>(r5, r8, r4)
                Qj.m0 r8 = new Qj.m0
                r8.<init>(r6)
                Xj.c r5 = Nj.Y.f13596a
                Xj.b r5 = Xj.b.f26480b
                Qj.g r8 = com.apple.android.music.library3.Q0.z(r8, r5)
                com.apple.android.music.concerts.ArtistConcertRoomViewModel$e r5 = new com.apple.android.music.concerts.ArtistConcertRoomViewModel$e
                r5.<init>(r4)
                Rj.k r8 = com.apple.android.music.library3.Q0.C(r8, r5)
                com.apple.android.music.concerts.ArtistConcertRoomViewModel$f r3 = new com.apple.android.music.concerts.ArtistConcertRoomViewModel$f
                r5 = 3
                r3.<init>(r5, r4)
                Qj.z r5 = new Qj.z
                r5.<init>(r8, r3)
                goto L72
            L66:
                r7 = move-exception
                goto L80
            L68:
                com.apple.android.music.concerts.c$a r8 = new com.apple.android.music.concerts.c$a
                r8.<init>(r4)
                Qj.j r5 = new Qj.j
                r5.<init>(r8)
            L72:
                r7.f42711b = r4
                r7.f42710a = r2
                java.lang.Object r7 = com.apple.android.music.library3.Q0.q(r1, r5, r7)
                if (r7 != r0) goto L7d
            L7c:
                return r0
            L7d:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L80:
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.concerts.ArtistConcertRoomViewModel.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ArtistConcertRoomViewModel$uiState$1", f = "ArtistConcertRoomViewModel.kt", l = {37}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<InterfaceC1833h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42715a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistConcertRoomViewModel.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Unit> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42715a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Pj.h hVar = ArtistConcertRoomViewModel.this.loadPage;
                Unit unit = Unit.f62964a;
                this.f42715a = 1;
                if (hVar.I(unit, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ArtistConcertRoomViewModel$uiState$2$1", f = "ArtistConcertRoomViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<MediaApiResponse, Continuation<? super com.apple.android.music.concerts.c>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f42717a;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = ArtistConcertRoomViewModel.this.new e(continuation);
            eVar.f42717a = obj;
            return eVar;
        }

        @Override // p308oi.p
        public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super com.apple.android.music.concerts.c> continuation) {
            return ((e) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Error[] errors;
            Error[] errors2;
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f42717a;
            List listM0 = null;
            listM0 = null;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
            if (mediaApiResponse != null && (((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0) && mediaEntity != null)) {
                Attributes attributes = mediaEntity.getAttributes();
                ArtistConcertRoomViewModel.this.setShareUrl(attributes != null ? attributes.getUrl() : null);
                return new com.apple.android.music.concerts.c.C0512c(mediaEntity);
            }
            if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
                listM0 = p042bi.n.m0(errors);
            }
            return new com.apple.android.music.concerts.c.a(listM0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ArtistConcertRoomViewModel$uiState$2$2", f = "ArtistConcertRoomViewModel.kt", l = {72}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.q<InterfaceC1833h<? super com.apple.android.music.concerts.c>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42720b;

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super com.apple.android.music.concerts.c> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            f fVar = new f(3, continuation);
            fVar.f42720b = interfaceC1833h;
            return fVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42719a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42720b;
                com.apple.android.music.concerts.c.a aVar2 = new com.apple.android.music.concerts.c.a(null);
                this.f42719a = 1;
                if (interfaceC1833h.emit(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public /* synthetic */ ArtistConcertRoomViewModel(String str, p200j8.u uVar, int i10, C5263g c5263g) {
        this(str, (i10 & 2) != 0 ? new p200j8.u() : uVar);
    }

    public final String getShareUrl() {
        return this.shareUrl;
    }

    public final x0<com.apple.android.music.concerts.c> getUiState() {
        return this.uiState;
    }

    public final void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public ArtistConcertRoomViewModel(String str, p200j8.u dataSource) {
        kotlin.jvm.internal.l.g(dataSource, "dataSource");
        this.artistId = str;
        Pj.c cVarA = Pj.k.a(-1, 6, null);
        this.loadPage = cVarA;
        this.uiState = Q0.E(Q0.H(new C1849y(Q0.D(cVarA), new d(null)), new c(null, dataSource, this)), c0.a(this), u0.a.a(2), new com.apple.android.music.concerts.c.b(str));
    }

    public static /* synthetic */ void getUiState$annotations() {
    }
}
