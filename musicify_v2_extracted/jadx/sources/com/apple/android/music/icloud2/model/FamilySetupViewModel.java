package com.apple.android.music.icloud2.model;

import J3.B;
import J3.C1340h;
import Nj.C1699g;
import Nj.G;
import Pj.h;
import Pj.k;
import Qj.C1846v;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.i;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 &2\u00020\u0001:\u0003'()B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0011R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u00128\u0006¢\u0006\f\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010\u0016R\u0016\u0010$\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "familyViewModel", "", "checkEligibility", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V", "createFamily", "onRequestFailed", "()V", "LQj/j0;", "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "LPj/h;", "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b;", "_createOutcome", "LPj/h;", "LQj/g;", "createOutcome", "LQj/g;", "getCreateOutcome", "()LQj/g;", "", "_navigateToFamilyInfo", "navigateToFamilyInfo", "getNavigateToFamilyInfo", "hasCheckedEligibility", "Z", "Companion", "c", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilySetupViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "FamilySetupViewModel";
    private final h<b> _createOutcome;
    private final j0<Boolean> _navigateToFamilyInfo;
    private final j0<c> _state;
    private final InterfaceC1832g<b> createOutcome;
    private boolean hasCheckedEligibility;
    private final x0<Boolean> navigateToFamilyInfo;
    private final x0<c> state;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f43556a = new a();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public final int hashCode() {
                return 409749248;
            }

            public final String toString() {
                return "Created";
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilySetupViewModel$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0524b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f43557a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f43558b;

            public C0524b(String str, String str2) {
                this.f43557a = str;
                this.f43558b = str2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0524b)) {
                    return false;
                }
                C0524b c0524b = (C0524b) obj;
                return l.c(this.f43557a, c0524b.f43557a) && l.c(this.f43558b, c0524b.f43558b);
            }

            public final int hashCode() {
                String str = this.f43557a;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f43558b;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("ShowMessage(title=");
                sb2.append(this.f43557a);
                sb2.append(", message=");
                return B.a(sb2, this.f43558b, ")");
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Boolean f43559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f43560b;

        public c() {
            this(0);
        }

        public static c a(c cVar, boolean z10) {
            Boolean bool = cVar.f43559a;
            cVar.getClass();
            return new c(bool, z10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return l.c(this.f43559a, cVar.f43559a) && this.f43560b == cVar.f43560b;
        }

        public final int hashCode() {
            Boolean bool = this.f43559a;
            return Boolean.hashCode(this.f43560b) + ((bool == null ? 0 : bool.hashCode()) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FamilySetupUiState(isEligible=");
            sb2.append(this.f43559a);
            sb2.append(", isWorking=");
            return C1340h.b(sb2, this.f43560b, ")");
        }

        public /* synthetic */ c(int i10) {
            this(null, false);
        }

        public c(Boolean bool, boolean z10) {
            this.f43559a = bool;
            this.f43560b = z10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$checkEligibility$2", f = "FamilySetupViewModel.kt", l = {78}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f43562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ FamilySetupViewModel f43563c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$checkEligibility$2$1", f = "FamilySetupViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends i implements q<InterfaceC1833h<? super FamilyEligibilityResponse>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilySetupViewModel f43564a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FamilySetupViewModel familySetupViewModel, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f43564a = familySetupViewModel;
            }

            @Override // p308oi.q
            public final Object invoke(InterfaceC1833h<? super FamilyEligibilityResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
                return new a(this.f43564a, continuation).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                j0 j0Var = this.f43564a._state;
                do {
                    value = j0Var.getValue();
                } while (!j0Var.compareAndSet(value, c.a((c) value, false)));
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilySetupViewModel f43565a;

            public b(FamilySetupViewModel familySetupViewModel) {
                this.f43565a = familySetupViewModel;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object value;
                Boolean boolValueOf;
                FamilyEligibilityResponse familyEligibilityResponse = (FamilyEligibilityResponse) obj;
                boolean zC = familyEligibilityResponse != null ? l.c(familyEligibilityResponse.isEligible(), Boolean.FALSE) : false;
                boolean z10 = !zC;
                String unused = FamilySetupViewModel.TAG;
                FamilySetupViewModel familySetupViewModel = this.f43565a;
                j0 j0Var = familySetupViewModel._state;
                do {
                    value = j0Var.getValue();
                    boolValueOf = Boolean.valueOf(z10);
                    ((c) value).getClass();
                } while (!j0Var.compareAndSet(value, new c(boolValueOf, false)));
                if (zC) {
                    familySetupViewModel._navigateToFamilyInfo.setValue(Boolean.TRUE);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(FamilyViewModel familyViewModel, FamilySetupViewModel familySetupViewModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f43562b = familyViewModel;
            this.f43563c = familySetupViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f43562b, this.f43563c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43561a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1832g<FamilyEligibilityResponse> interfaceC1832gCheckEligibilityToOrganizeFamily = this.f43562b.checkEligibilityToOrganizeFamily();
                FamilySetupViewModel familySetupViewModel = this.f43563c;
                C1846v c1846v = new C1846v(interfaceC1832gCheckEligibilityToOrganizeFamily, new a(familySetupViewModel, null));
                b bVar = new b(familySetupViewModel);
                this.f43561a = 1;
                if (c1846v.collect(bVar, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$createFamily$2", f = "FamilySetupViewModel.kt", l = {111}, m = "invokeSuspend")
    public static final class e extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f43567b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ FamilySetupViewModel f43568c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$createFamily$2$1", f = "FamilySetupViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends i implements q<InterfaceC1833h<? super FamilyResponse>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilySetupViewModel f43569a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FamilySetupViewModel familySetupViewModel, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f43569a = familySetupViewModel;
            }

            @Override // p308oi.q
            public final Object invoke(InterfaceC1833h<? super FamilyResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
                return new a(this.f43569a, continuation).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                j0 j0Var = this.f43569a._state;
                do {
                    value = j0Var.getValue();
                } while (!j0Var.compareAndSet(value, c.a((c) value, false)));
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilySetupViewModel f43570a;

            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$createFamily$2$2", f = "FamilySetupViewModel.kt", l = {115, BR.elapsedTimeFormatted, 127}, m = "emit")
            public static final class a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public b f43571a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public FamilyResponse f43572b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f43573c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public /* synthetic */ Object f43574d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ b<T> f43575e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public int f43576f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(b<? super T> bVar, Continuation<? super a> continuation) {
                    super(continuation);
                    this.f43575e = bVar;
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f43574d = obj;
                    this.f43576f |= Integer.MIN_VALUE;
                    return this.f43575e.emit(null, this);
                }
            }

            public b(FamilySetupViewModel familySetupViewModel) {
                this.f43570a = familySetupViewModel;
            }

            /* JADX WARN: Code duplicated, block: B:34:0x0081 A[PHI: r9 r10 r11
              0x0081: PHI (r9v2 'this' com.apple.android.music.icloud2.model.FamilySetupViewModel$e$b<T>) = 
              (r9v0 'this' com.apple.android.music.icloud2.model.FamilySetupViewModel$e$b<T> A[IMMUTABLE_TYPE, THIS])
              (r9v0 'this' com.apple.android.music.icloud2.model.FamilySetupViewModel$e$b<T> A[IMMUTABLE_TYPE, THIS])
              (r9v1 'this' com.apple.android.music.icloud2.model.FamilySetupViewModel$e$b<T>)
              (r9v14 'this' com.apple.android.music.icloud2.model.FamilySetupViewModel$e$b<T>)
             binds: [B:28:0x005c, B:30:0x006f, B:33:0x0074, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]
              0x0081: PHI (r10v2 com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse) = 
              (r10v0 com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse)
              (r10v0 com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse)
              (r10v1 com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse)
              (r10v7 com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse)
             binds: [B:28:0x005c, B:30:0x006f, B:33:0x0074, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]
              0x0081: PHI (r11v7 int) = (r11v3 int), (r11v3 int), (r11v6 int), (r11v20 int) binds: [B:28:0x005c, B:30:0x006f, B:33:0x0074, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:39:0x009d  */
            /* JADX WARN: Code duplicated, block: B:44:0x00b3 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
            /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
            /* JADX WARN: Code duplicated, block: B:48:0x00bd  */
            /* JADX WARN: Code duplicated, block: B:50:0x00c3 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:51:0x00c5  */
            /* JADX WARN: Code duplicated, block: B:52:0x00ca  */
            /* JADX WARN: Code duplicated, block: B:54:0x00cd  */
            /* JADX WARN: Code duplicated, block: B:59:0x00dc  */
            /* JADX WARN: Code duplicated, block: B:60:0x00e1  */
            /* JADX WARN: Code duplicated, block: B:62:0x00e4  */
            /* JADX WARN: Code duplicated, block: B:63:0x00e9  */
            /* JADX WARN: Code duplicated, block: B:71:0x0102  */
            /* JADX WARN: Code duplicated, block: B:73:0x010d  */
            /* JADX WARN: Code duplicated, block: B:75:0x0112  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:40:0x00ad, code lost:
            
                if (r9.I(r10, r0) == r1) goto L66;
             */
            /* JADX WARN: Code restructure failed: missing block: B:65:0x00f7, code lost:
            
                if (r9.I(r11, r0) == r1) goto L66;
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // Qj.InterfaceC1833h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
                /*
                    Method dump skipped, instruction units count: 280
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.icloud2.model.FamilySetupViewModel.e.b.emit(com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(FamilyViewModel familyViewModel, FamilySetupViewModel familySetupViewModel, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f43567b = familyViewModel;
            this.f43568c = familySetupViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f43567b, this.f43568c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43566a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1832g<FamilyResponse> interfaceC1832gCreateFamilyIfEligible = this.f43567b.createFamilyIfEligible();
                FamilySetupViewModel familySetupViewModel = this.f43568c;
                C1846v c1846v = new C1846v(interfaceC1832gCreateFamilyIfEligible, new a(familySetupViewModel, null));
                b bVar = new b(familySetupViewModel);
                this.f43566a = 1;
                if (c1846v.collect(bVar, this) == aVar) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamilySetupViewModel(Application application) {
        super(application);
        l.g(application, "application");
        y0 y0VarA = z0.a(new c(0));
        this._state = y0VarA;
        this.state = Q0.f(y0VarA);
        Pj.c cVarA = k.a(-2, 6, null);
        this._createOutcome = cVarA;
        this.createOutcome = Q0.D(cVarA);
        y0 y0VarA2 = z0.a(Boolean.FALSE);
        this._navigateToFamilyInfo = y0VarA2;
        this.navigateToFamilyInfo = Q0.f(y0VarA2);
    }

    public final void checkEligibility(FamilyViewModel familyViewModel) {
        c value;
        l.g(familyViewModel, "familyViewModel");
        if (this.hasCheckedEligibility) {
            return;
        }
        this.hasCheckedEligibility = true;
        j0<c> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, c.a(value, true)));
        C1699g.c(c0.a(this), null, null, new d(familyViewModel, this, null), 3);
    }

    public final void createFamily(FamilyViewModel familyViewModel) {
        c value;
        l.g(familyViewModel, "familyViewModel");
        if (this._state.getValue().f43560b) {
            return;
        }
        j0<c> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, c.a(value, true)));
        C1699g.c(c0.a(this), null, null, new e(familyViewModel, this, null), 3);
    }

    public final InterfaceC1832g<b> getCreateOutcome() {
        return this.createOutcome;
    }

    public final x0<Boolean> getNavigateToFamilyInfo() {
        return this.navigateToFamilyInfo;
    }

    public final x0<c> getState() {
        return this.state;
    }

    public final void onRequestFailed() {
        c value;
        j0<c> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, c.a(value, false)));
    }
}
