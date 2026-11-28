package com.apple.android.music.settings2.model;

import ai.C8537n;
import ai.C8541r;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import com.apple.android.music.library3.C12947Q0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p138G8.C1592m;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p679hi.InterfaceC18961a;
import p712ja.C19388L0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J#\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0003R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/settings2/model/PinViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "close", "open", "", "pin", "Lkotlin/Function0;", "onUnlocked", "onPinEntered", "(Ljava/lang/String;Loi/a;)V", "dismiss", "LQj/j0;", "Lcom/apple/android/music/settings2/model/PinViewModel$a;", "_uiState", "LQj/j0;", "LQj/x0;", "uiState", "LQj/x0;", "getUiState", "()LQj/x0;", "storedPin", "Ljava/lang/String;", "pendingPin", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PinViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private final InterfaceC4871j0<C15057a> _uiState;
    private String pendingPin;
    private String storedPin;
    private final InterfaceC4899x0<C15057a> uiState;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.PinViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15057a {

        /* JADX INFO: renamed from: a */
        public final boolean f51184a;

        /* JADX INFO: renamed from: b */
        public final EnumC15058b f51185b;

        /* JADX INFO: renamed from: c */
        public final boolean f51186c;

        /* JADX INFO: renamed from: d */
        public final int f51187d;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.PinViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f51188a;

            static {
                int[] iArr = new int[EnumC15058b.values().length];
                try {
                    iArr[EnumC15058b.CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC15058b.CONFIRM.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC15058b.UNLOCK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f51188a = iArr;
            }
        }

        public C15057a() {
            this(0);
        }

        /* JADX INFO: renamed from: a */
        public static C15057a m19081a(C15057a c15057a, EnumC15058b stage, boolean z10, int i10, int i11) {
            boolean z11 = (i11 & 1) != 0 ? c15057a.f51184a : false;
            if ((i11 & 2) != 0) {
                stage = c15057a.f51185b;
            }
            if ((i11 & 8) != 0) {
                i10 = c15057a.f51187d;
            }
            c15057a.getClass();
            C19981l.m26525g(stage, "stage");
            return new C15057a(z11, stage, z10, i10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15057a)) {
                return false;
            }
            C15057a c15057a = (C15057a) obj;
            return this.f51184a == c15057a.f51184a && this.f51185b == c15057a.f51185b && this.f51186c == c15057a.f51186c && this.f51187d == c15057a.f51187d;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f51187d) + C1364j.m2296b((this.f51185b.hashCode() + (Boolean.hashCode(this.f51184a) * 31)) * 31, 31, this.f51186c);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PinUiState(isDialogOpen=");
            sb2.append(this.f51184a);
            sb2.append(", stage=");
            sb2.append(this.f51185b);
            sb2.append(", isError=");
            sb2.append(this.f51186c);
            sb2.append(", entryAttempt=");
            return C1592m.m2677b(this.f51187d, ")", sb2);
        }

        public C15057a(boolean z10, EnumC15058b stage, boolean z11, int i10) {
            C19981l.m26525g(stage, "stage");
            this.f51184a = z10;
            this.f51185b = stage;
            this.f51186c = z11;
            this.f51187d = i10;
        }

        public /* synthetic */ C15057a(int i10) {
            this(false, EnumC15058b.UNLOCK, false, 0);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.PinViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC15058b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ EnumC15058b[] $VALUES;
        public static final EnumC15058b CONFIRM;
        public static final EnumC15058b CREATE;
        public static final EnumC15058b UNLOCK;

        static {
            EnumC15058b enumC15058b = new EnumC15058b("CREATE", 0);
            CREATE = enumC15058b;
            EnumC15058b enumC15058b2 = new EnumC15058b("CONFIRM", 1);
            CONFIRM = enumC15058b2;
            EnumC15058b enumC15058b3 = new EnumC15058b("UNLOCK", 2);
            UNLOCK = enumC15058b3;
            EnumC15058b[] enumC15058bArr = {enumC15058b, enumC15058b2, enumC15058b3};
            $VALUES = enumC15058bArr;
            $ENTRIES = C17167h0.m21477e(enumC15058bArr);
        }

        public EnumC15058b() {
            throw null;
        }

        public static EnumC15058b valueOf(String str) {
            return (EnumC15058b) Enum.valueOf(EnumC15058b.class, str);
        }

        public static EnumC15058b[] values() {
            return (EnumC15058b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.PinViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15059c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51189a;

        static {
            int[] iArr = new int[EnumC15058b.values().length];
            try {
                iArr[EnumC15058b.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC15058b.CONFIRM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC15058b.UNLOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f51189a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.PinViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.PinViewModel$open$1", m24904f = "PinViewModel.kt", m24905l = {103}, m24906m = "invokeSuspend")
    public static final class C15060d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51190a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.PinViewModel$d$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.PinViewModel$open$1$pin$1", m24904f = "PinViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {
            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                return (String) C19388L0.m25696a().m25679d(C19388L0.f62085e, "-1");
            }
        }

        public C15060d(Continuation<? super C15060d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PinViewModel.this.new C15060d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15060d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object value;
            EnumC15058b stage;
            int i10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = this.f51190a;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                a aVar = new a(2, null);
                this.f51190a = 1;
                obj = C4101g.m6224f(executorC7857b, aVar, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            String str = (String) obj;
            PinViewModel pinViewModel = PinViewModel.this;
            pinViewModel.storedPin = str;
            InterfaceC4871j0 interfaceC4871j0 = pinViewModel._uiState;
            do {
                value = interfaceC4871j0.getValue();
                C15057a c15057a = (C15057a) value;
                stage = C19981l.m26521c(str, "-1") ? EnumC15058b.CREATE : EnumC15058b.UNLOCK;
                i10 = c15057a.f51187d + 1;
                C19981l.m26525g(stage, "stage");
            } while (!interfaceC4871j0.compareAndSet(value, new C15057a(true, stage, false, i10)));
            return Unit.f64582a;
        }
    }

    public PinViewModel() {
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C15057a(0));
        this._uiState = c4901y0M7132a;
        this.uiState = C12947Q0.m16676f(c4901y0M7132a);
        this.storedPin = "-1";
    }

    private final void close() {
        C15057a value;
        this.pendingPin = null;
        InterfaceC4871j0<C15057a> interfaceC4871j0 = this._uiState;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C15057a.m19081a(value, null, false, 0, 10)));
    }

    public final void dismiss() {
        close();
    }

    public final InterfaceC4899x0<C15057a> getUiState() {
        return this.uiState;
    }

    public final void onPinEntered(String pin, InterfaceC21222a<Unit> onUnlocked) {
        C15057a value;
        C15057a c15057a;
        C15057a value2;
        C15057a c15057a2;
        C15057a value3;
        C15057a c15057a3;
        C19981l.m26525g(pin, "pin");
        C19981l.m26525g(onUnlocked, "onUnlocked");
        int i10 = C15059c.f51189a[this._uiState.getValue().f51185b.ordinal()];
        if (i10 == 1) {
            this.pendingPin = pin;
            InterfaceC4871j0<C15057a> interfaceC4871j0 = this._uiState;
            do {
                value = interfaceC4871j0.getValue();
                c15057a = value;
            } while (!interfaceC4871j0.compareAndSet(value, C15057a.m19081a(c15057a, EnumC15058b.CONFIRM, false, c15057a.f51187d + 1, 1)));
            return;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new C8537n();
            }
            if (pin.equals(this.storedPin)) {
                close();
                onUnlocked.invoke();
                return;
            } else {
                InterfaceC4871j0<C15057a> interfaceC4871j1 = this._uiState;
                do {
                    value3 = interfaceC4871j1.getValue();
                    c15057a3 = value3;
                } while (!interfaceC4871j1.compareAndSet(value3, C15057a.m19081a(c15057a3, null, true, c15057a3.f51187d + 1, 3)));
                return;
            }
        }
        if (pin.equals(this.pendingPin)) {
            C19388L0.m25696a().m25683h(C19388L0.f62085e, pin);
            close();
            onUnlocked.invoke();
        } else {
            this.pendingPin = null;
            InterfaceC4871j0<C15057a> interfaceC4871j2 = this._uiState;
            do {
                value2 = interfaceC4871j2.getValue();
                c15057a2 = value2;
            } while (!interfaceC4871j2.compareAndSet(value2, C15057a.m19081a(c15057a2, EnumC15058b.CREATE, true, c15057a2.f51187d + 1, 1)));
        }
    }

    public final void open() {
        this.pendingPin = null;
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15060d(null), 3);
    }
}
