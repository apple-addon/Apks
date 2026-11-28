package com.apple.android.music.icloud2.model;

import ai.C8541r;
import android.app.Application;
import android.util.Log;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p195J3.C2501h;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p347Qb.C4777a;
import p355Qj.C4894v;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 &2\u00020\u0001:\u0003'()B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0011R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u00128\u0006¢\u0006\f\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010\u0016R\u0016\u0010$\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "familyViewModel", "", "checkEligibility", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V", "createFamily", "onRequestFailed", "()V", "LQj/j0;", "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "LPj/h;", "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b;", "_createOutcome", "LPj/h;", "LQj/g;", "createOutcome", "LQj/g;", "getCreateOutcome", "()LQj/g;", "", "_navigateToFamilyInfo", "navigateToFamilyInfo", "getNavigateToFamilyInfo", "hasCheckedEligibility", "Z", "Companion", "c", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FamilySetupViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "FamilySetupViewModel";
    private final InterfaceC4682h<AbstractC12555b> _createOutcome;
    private final InterfaceC4871j0<Boolean> _navigateToFamilyInfo;
    private final InterfaceC4871j0<C12556c> _state;
    private final InterfaceC4864g<AbstractC12555b> createOutcome;
    private boolean hasCheckedEligibility;
    private final InterfaceC4899x0<Boolean> navigateToFamilyInfo;
    private final InterfaceC4899x0<C12556c> state;

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilySetupViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC12555b {

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilySetupViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC12555b {

            /* JADX INFO: renamed from: a */
            public static final a f44774a = new a();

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

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilySetupViewModel$b$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC12555b {

            /* JADX INFO: renamed from: a */
            public final String f44775a;

            /* JADX INFO: renamed from: b */
            public final String f44776b;

            public b(String str, String str2) {
                this.f44775a = str;
                this.f44776b = str2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return C19981l.m26521c(this.f44775a, bVar.f44775a) && C19981l.m26521c(this.f44776b, bVar.f44776b);
            }

            public final int hashCode() {
                String str = this.f44775a;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f44776b;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("ShowMessage(title=");
                sb2.append(this.f44775a);
                sb2.append(", message=");
                return C2446B.m3847a(sb2, this.f44776b, ")");
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilySetupViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12556c {

        /* JADX INFO: renamed from: a */
        public final Boolean f44777a;

        /* JADX INFO: renamed from: b */
        public final boolean f44778b;

        public C12556c() {
            this(0);
        }

        /* JADX INFO: renamed from: a */
        public static C12556c m16400a(C12556c c12556c, boolean z10) {
            Boolean bool = c12556c.f44777a;
            c12556c.getClass();
            return new C12556c(bool, z10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12556c)) {
                return false;
            }
            C12556c c12556c = (C12556c) obj;
            return C19981l.m26521c(this.f44777a, c12556c.f44777a) && this.f44778b == c12556c.f44778b;
        }

        public final int hashCode() {
            Boolean bool = this.f44777a;
            return Boolean.hashCode(this.f44778b) + ((bool == null ? 0 : bool.hashCode()) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FamilySetupUiState(isEligible=");
            sb2.append(this.f44777a);
            sb2.append(", isWorking=");
            return C2501h.m3991b(sb2, this.f44778b, ")");
        }

        public /* synthetic */ C12556c(int i10) {
            this(null, false);
        }

        public C12556c(Boolean bool, boolean z10) {
            this.f44777a = bool;
            this.f44778b = z10;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilySetupViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$checkEligibility$2", m24904f = "FamilySetupViewModel.kt", m24905l = {78}, m24906m = "invokeSuspend")
    public static final class C12557d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44779a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FamilyViewModel f44780b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ FamilySetupViewModel f44781c;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilySetupViewModel$d$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$checkEligibility$2$1", m24904f = "FamilySetupViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyEligibilityResponse>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilySetupViewModel f44782a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FamilySetupViewModel familySetupViewModel, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f44782a = familySetupViewModel;
            }

            @Override // p803oi.InterfaceC21238q
            public final Object invoke(InterfaceC4866h<? super FamilyEligibilityResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
                return new a(this.f44782a, continuation).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Object value;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                InterfaceC4871j0 interfaceC4871j0 = this.f44782a._state;
                do {
                    value = interfaceC4871j0.getValue();
                } while (!interfaceC4871j0.compareAndSet(value, C12556c.m16400a((C12556c) value, false)));
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilySetupViewModel$d$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilySetupViewModel f44783a;

            public b(FamilySetupViewModel familySetupViewModel) {
                this.f44783a = familySetupViewModel;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object value;
                Boolean boolValueOf;
                FamilyEligibilityResponse familyEligibilityResponse = (FamilyEligibilityResponse) obj;
                boolean zM26521c = familyEligibilityResponse != null ? C19981l.m26521c(familyEligibilityResponse.isEligible(), Boolean.FALSE) : false;
                boolean z10 = !zM26521c;
                String unused = FamilySetupViewModel.TAG;
                FamilySetupViewModel familySetupViewModel = this.f44783a;
                InterfaceC4871j0 interfaceC4871j0 = familySetupViewModel._state;
                do {
                    value = interfaceC4871j0.getValue();
                    boolValueOf = Boolean.valueOf(z10);
                    ((C12556c) value).getClass();
                } while (!interfaceC4871j0.compareAndSet(value, new C12556c(boolValueOf, false)));
                if (zM26521c) {
                    familySetupViewModel._navigateToFamilyInfo.setValue(Boolean.TRUE);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12557d(FamilyViewModel familyViewModel, FamilySetupViewModel familySetupViewModel, Continuation<? super C12557d> continuation) {
            super(2, continuation);
            this.f44780b = familyViewModel;
            this.f44781c = familySetupViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12557d(this.f44780b, this.f44781c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12557d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44779a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4864g<FamilyEligibilityResponse> interfaceC4864gCheckEligibilityToOrganizeFamily = this.f44780b.checkEligibilityToOrganizeFamily();
                FamilySetupViewModel familySetupViewModel = this.f44781c;
                C4894v c4894v = new C4894v(interfaceC4864gCheckEligibilityToOrganizeFamily, new a(familySetupViewModel, null));
                b bVar = new b(familySetupViewModel);
                this.f44779a = 1;
                if (c4894v.collect(bVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilySetupViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$createFamily$2", m24904f = "FamilySetupViewModel.kt", m24905l = {111}, m24906m = "invokeSuspend")
    public static final class C12558e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44784a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FamilyViewModel f44785b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ FamilySetupViewModel f44786c;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilySetupViewModel$e$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$createFamily$2$1", m24904f = "FamilySetupViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyResponse>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilySetupViewModel f44787a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FamilySetupViewModel familySetupViewModel, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f44787a = familySetupViewModel;
            }

            @Override // p803oi.InterfaceC21238q
            public final Object invoke(InterfaceC4866h<? super FamilyResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
                return new a(this.f44787a, continuation).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Object value;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                InterfaceC4871j0 interfaceC4871j0 = this.f44787a._state;
                do {
                    value = interfaceC4871j0.getValue();
                } while (!interfaceC4871j0.compareAndSet(value, C12556c.m16400a((C12556c) value, false)));
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilySetupViewModel$e$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilySetupViewModel f44788a;

            /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilySetupViewModel$e$b$a */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$createFamily$2$2", m24904f = "FamilySetupViewModel.kt", m24905l = {115, C13449BR.elapsedTimeFormatted, 127}, m24906m = "emit")
            public static final class a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public b f44789a;

                /* JADX INFO: renamed from: b */
                public FamilyResponse f44790b;

                /* JADX INFO: renamed from: c */
                public int f44791c;

                /* JADX INFO: renamed from: d */
                public /* synthetic */ Object f44792d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ b<T> f44793e;

                /* JADX INFO: renamed from: f */
                public int f44794f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(b<? super T> bVar, Continuation<? super a> continuation) {
                    super(continuation);
                    this.f44793e = bVar;
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f44792d = obj;
                    this.f44794f |= Integer.MIN_VALUE;
                    return this.f44793e.emit(null, this);
                }
            }

            public b(FamilySetupViewModel familySetupViewModel) {
                this.f44788a = familySetupViewModel;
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
            
                if (r9.mo6942I(r10, r0) == r1) goto L66;
             */
            /* JADX WARN: Code restructure failed: missing block: B:65:0x00f7, code lost:
            
                if (r9.mo6942I(r11, r0) == r1) goto L66;
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p355Qj.InterfaceC4866h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(FamilyResponse familyResponse, Continuation<? super Unit> continuation) {
                a aVar;
                int i10;
                InterfaceC4871j0 interfaceC4871j0;
                Object value;
                FamilySetupViewModel familySetupViewModel;
                String title;
                String statusMessage;
                String title2;
                String statusMessage2;
                if (continuation instanceof a) {
                    aVar = (a) continuation;
                    int i11 = aVar.f44794f;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        aVar.f44794f = i11 - Integer.MIN_VALUE;
                    } else {
                        aVar = new a(this, continuation);
                    }
                } else {
                    aVar = new a(this, continuation);
                }
                Object obj = aVar.f44792d;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i12 = aVar.f44794f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        if (i12 == 2) {
                            C8541r.m11034b(obj);
                            return Unit.f64582a;
                        }
                        if (i12 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                        return Unit.f64582a;
                    }
                    int i13 = aVar.f44791c;
                    familyResponse = aVar.f44790b;
                    b<T> bVar = aVar.f44789a;
                    try {
                        C8541r.m11034b(obj);
                        i10 = i13;
                        this = bVar;
                    } catch (Exception e10) {
                        i10 = i13;
                        this = bVar;
                        e = e10;
                        C4060K.m6151c(Log.d(FamilySetupViewModel.TAG, "createFamily: subscription refresh failed, continuing", e));
                    }
                    interfaceC4871j0 = this.f44788a._state;
                    do {
                        value = interfaceC4871j0.getValue();
                    } while (!interfaceC4871j0.compareAndSet(value, C12556c.m16400a((C12556c) value, false)));
                    familySetupViewModel = this.f44788a;
                    if (i10 != 0) {
                        InterfaceC4682h interfaceC4682h = familySetupViewModel._createOutcome;
                        AbstractC12555b.a aVar2 = AbstractC12555b.a.f44774a;
                        aVar.f44789a = null;
                        aVar.f44790b = null;
                        aVar.f44794f = 2;
                    } else {
                        if (familyResponse != null) {
                            title = familyResponse.getTitle();
                        } else {
                            title = null;
                        }
                        if (title != null || title.length() == 0) {
                            if (familyResponse != null) {
                                statusMessage = familyResponse.getStatusMessage();
                            } else {
                                statusMessage = null;
                            }
                            if (statusMessage != null || statusMessage.length() == 0) {
                                String unused = FamilySetupViewModel.TAG;
                                if (familyResponse != null) {
                                    new Integer(familyResponse.getErrorNumber());
                                }
                                if (familyResponse != null) {
                                    familyResponse.getTitle();
                                }
                                if (familyResponse != null) {
                                    familyResponse.getStatusMessage();
                                }
                                return Unit.f64582a;
                            }
                        }
                        InterfaceC4682h interfaceC4682h2 = familySetupViewModel._createOutcome;
                        if (familyResponse != null) {
                            title2 = familyResponse.getTitle();
                        } else {
                            title2 = null;
                        }
                        if (familyResponse != null) {
                            statusMessage2 = familyResponse.getStatusMessage();
                        } else {
                            statusMessage2 = null;
                        }
                        AbstractC12555b.b bVar2 = new AbstractC12555b.b(title2, statusMessage2);
                        aVar.f44789a = null;
                        aVar.f44790b = null;
                        aVar.f44794f = 3;
                    }
                    return enumC18475a;
                }
                C8541r.m11034b(obj);
                i10 = (familyResponse == null || familyResponse.getStatus() != 0) ? 0 : 1;
                if (i10 != 0) {
                    try {
                        C4777a c4777a = C4777a.f15977a;
                        aVar.f44789a = this;
                        aVar.f44790b = familyResponse;
                        aVar.f44791c = i10;
                        aVar.f44794f = 1;
                        c4777a.getClass();
                        if (C4777a.m7049c(true, true, aVar) != enumC18475a) {
                            interfaceC4871j0 = this.f44788a._state;
                            do {
                                value = interfaceC4871j0.getValue();
                            } while (!interfaceC4871j0.compareAndSet(value, C12556c.m16400a((C12556c) value, false)));
                            familySetupViewModel = this.f44788a;
                            if (i10 != 0) {
                                InterfaceC4682h interfaceC4682h3 = familySetupViewModel._createOutcome;
                                AbstractC12555b.a aVar3 = AbstractC12555b.a.f44774a;
                                aVar.f44789a = null;
                                aVar.f44790b = null;
                                aVar.f44794f = 2;
                            } else {
                                if (familyResponse != null) {
                                    title = familyResponse.getTitle();
                                } else {
                                    title = null;
                                }
                                if (title != null) {
                                    if (familyResponse != null) {
                                        statusMessage = familyResponse.getStatusMessage();
                                    } else {
                                        statusMessage = null;
                                    }
                                    if (statusMessage != null) {
                                    }
                                    String unused2 = FamilySetupViewModel.TAG;
                                    if (familyResponse != null) {
                                        new Integer(familyResponse.getErrorNumber());
                                    }
                                    if (familyResponse != null) {
                                        familyResponse.getTitle();
                                    }
                                    if (familyResponse != null) {
                                        familyResponse.getStatusMessage();
                                    }
                                    return Unit.f64582a;
                                }
                                if (familyResponse != null) {
                                    statusMessage = familyResponse.getStatusMessage();
                                } else {
                                    statusMessage = null;
                                }
                                if (statusMessage != null) {
                                }
                                String unused3 = FamilySetupViewModel.TAG;
                                if (familyResponse != null) {
                                    new Integer(familyResponse.getErrorNumber());
                                }
                                if (familyResponse != null) {
                                    familyResponse.getTitle();
                                }
                                if (familyResponse != null) {
                                    familyResponse.getStatusMessage();
                                }
                                return Unit.f64582a;
                                InterfaceC4682h interfaceC4682h4 = familySetupViewModel._createOutcome;
                                if (familyResponse != null) {
                                    title2 = familyResponse.getTitle();
                                } else {
                                    title2 = null;
                                }
                                if (familyResponse != null) {
                                    statusMessage2 = familyResponse.getStatusMessage();
                                } else {
                                    statusMessage2 = null;
                                }
                                AbstractC12555b.b bVar3 = new AbstractC12555b.b(title2, statusMessage2);
                                aVar.f44789a = null;
                                aVar.f44790b = null;
                                aVar.f44794f = 3;
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        C4060K.m6151c(Log.d(FamilySetupViewModel.TAG, "createFamily: subscription refresh failed, continuing", e));
                    }
                } else {
                    interfaceC4871j0 = this.f44788a._state;
                    do {
                        value = interfaceC4871j0.getValue();
                    } while (!interfaceC4871j0.compareAndSet(value, C12556c.m16400a((C12556c) value, false)));
                    familySetupViewModel = this.f44788a;
                    if (i10 != 0) {
                        InterfaceC4682h interfaceC4682h5 = familySetupViewModel._createOutcome;
                        AbstractC12555b.a aVar4 = AbstractC12555b.a.f44774a;
                        aVar.f44789a = null;
                        aVar.f44790b = null;
                        aVar.f44794f = 2;
                    } else {
                        if (familyResponse != null) {
                            title = familyResponse.getTitle();
                        } else {
                            title = null;
                        }
                        if (title != null) {
                            if (familyResponse != null) {
                                statusMessage = familyResponse.getStatusMessage();
                            } else {
                                statusMessage = null;
                            }
                            if (statusMessage != null) {
                            }
                            String unused4 = FamilySetupViewModel.TAG;
                            if (familyResponse != null) {
                                new Integer(familyResponse.getErrorNumber());
                            }
                            if (familyResponse != null) {
                                familyResponse.getTitle();
                            }
                            if (familyResponse != null) {
                                familyResponse.getStatusMessage();
                            }
                            return Unit.f64582a;
                        }
                        if (familyResponse != null) {
                            statusMessage = familyResponse.getStatusMessage();
                        } else {
                            statusMessage = null;
                        }
                        if (statusMessage != null) {
                        }
                        String unused5 = FamilySetupViewModel.TAG;
                        if (familyResponse != null) {
                            new Integer(familyResponse.getErrorNumber());
                        }
                        if (familyResponse != null) {
                            familyResponse.getTitle();
                        }
                        if (familyResponse != null) {
                            familyResponse.getStatusMessage();
                        }
                        return Unit.f64582a;
                        InterfaceC4682h interfaceC4682h6 = familySetupViewModel._createOutcome;
                        if (familyResponse != null) {
                            title2 = familyResponse.getTitle();
                        } else {
                            title2 = null;
                        }
                        if (familyResponse != null) {
                            statusMessage2 = familyResponse.getStatusMessage();
                        } else {
                            statusMessage2 = null;
                        }
                        AbstractC12555b.b bVar4 = new AbstractC12555b.b(title2, statusMessage2);
                        aVar.f44789a = null;
                        aVar.f44790b = null;
                        aVar.f44794f = 3;
                    }
                }
                return enumC18475a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12558e(FamilyViewModel familyViewModel, FamilySetupViewModel familySetupViewModel, Continuation<? super C12558e> continuation) {
            super(2, continuation);
            this.f44785b = familyViewModel;
            this.f44786c = familySetupViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12558e(this.f44785b, this.f44786c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12558e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44784a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4864g<FamilyResponse> interfaceC4864gCreateFamilyIfEligible = this.f44785b.createFamilyIfEligible();
                FamilySetupViewModel familySetupViewModel = this.f44786c;
                C4894v c4894v = new C4894v(interfaceC4864gCreateFamilyIfEligible, new a(familySetupViewModel, null));
                b bVar = new b(familySetupViewModel);
                this.f44784a = 1;
                if (c4894v.collect(bVar, this) == enumC18475a) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamilySetupViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C12556c(0));
        this._state = c4901y0M7132a;
        this.state = C12947Q0.m16676f(c4901y0M7132a);
        C4677c c4677cM6971a = C4685k.m6971a(-2, 6, null);
        this._createOutcome = c4677cM6971a;
        this.createOutcome = C12947Q0.m16666D(c4677cM6971a);
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(Boolean.FALSE);
        this._navigateToFamilyInfo = c4901y0M7132a2;
        this.navigateToFamilyInfo = C12947Q0.m16676f(c4901y0M7132a2);
    }

    public final void checkEligibility(FamilyViewModel familyViewModel) {
        C12556c value;
        C19981l.m26525g(familyViewModel, "familyViewModel");
        if (this.hasCheckedEligibility) {
            return;
        }
        this.hasCheckedEligibility = true;
        InterfaceC4871j0<C12556c> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C12556c.m16400a(value, true)));
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12557d(familyViewModel, this, null), 3);
    }

    public final void createFamily(FamilyViewModel familyViewModel) {
        C12556c value;
        C19981l.m26525g(familyViewModel, "familyViewModel");
        if (this._state.getValue().f44778b) {
            return;
        }
        InterfaceC4871j0<C12556c> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C12556c.m16400a(value, true)));
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12558e(familyViewModel, this, null), 3);
    }

    public final InterfaceC4864g<AbstractC12555b> getCreateOutcome() {
        return this.createOutcome;
    }

    public final InterfaceC4899x0<Boolean> getNavigateToFamilyInfo() {
        return this.navigateToFamilyInfo;
    }

    public final InterfaceC4899x0<C12556c> getState() {
        return this.state;
    }

    public final void onRequestFailed() {
        C12556c value;
        InterfaceC4871j0<C12556c> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C12556c.m16400a(value, false)));
    }
}
