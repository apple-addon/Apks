package com.apple.android.music.settings2.model;

import F9.j;
import G8.m;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.apple.android.music.library3.Q0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p202ja.L0;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J#\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0003R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/settings2/model/PinViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "close", "open", "", "pin", "Lkotlin/Function0;", "onUnlocked", "onPinEntered", "(Ljava/lang/String;Loi/a;)V", "dismiss", "LQj/j0;", "Lcom/apple/android/music/settings2/model/PinViewModel$a;", "_uiState", "LQj/j0;", "LQj/x0;", "uiState", "LQj/x0;", "getUiState", "()LQj/x0;", "storedPin", "Ljava/lang/String;", "pendingPin", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PinViewModel extends b0 {
    public static final int $stable = 8;
    private final j0<a> _uiState;
    private String pendingPin;
    private String storedPin;
    private final x0<a> uiState;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f49813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f49814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f49815c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f49816d;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.PinViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0593a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f49817a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.CONFIRM.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.UNLOCK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f49817a = iArr;
            }
        }

        public a() {
            this(0);
        }

        public static a a(a aVar, b stage, boolean z10, int i10, int i11) {
            boolean z11 = (i11 & 1) != 0 ? aVar.f49813a : false;
            if ((i11 & 2) != 0) {
                stage = aVar.f49814b;
            }
            if ((i11 & 8) != 0) {
                i10 = aVar.f49816d;
            }
            aVar.getClass();
            l.g(stage, "stage");
            return new a(z11, stage, z10, i10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f49813a == aVar.f49813a && this.f49814b == aVar.f49814b && this.f49815c == aVar.f49815c && this.f49816d == aVar.f49816d;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f49816d) + j.b((this.f49814b.hashCode() + (Boolean.hashCode(this.f49813a) * 31)) * 31, 31, this.f49815c);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PinUiState(isDialogOpen=");
            sb2.append(this.f49813a);
            sb2.append(", stage=");
            sb2.append(this.f49814b);
            sb2.append(", isError=");
            sb2.append(this.f49815c);
            sb2.append(", entryAttempt=");
            return m.b(this.f49816d, ")", sb2);
        }

        public a(boolean z10, b stage, boolean z11, int i10) {
            l.g(stage, "stage");
            this.f49813a = z10;
            this.f49814b = stage;
            this.f49815c = z11;
            this.f49816d = i10;
        }

        public /* synthetic */ a(int i10) {
            this(false, b.UNLOCK, false, 0);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b CONFIRM;
        public static final b CREATE;
        public static final b UNLOCK;

        static {
            b bVar = new b("CREATE", 0);
            CREATE = bVar;
            b bVar2 = new b("CONFIRM", 1);
            CONFIRM = bVar2;
            b bVar3 = new b("UNLOCK", 2);
            UNLOCK = bVar3;
            b[] bVarArr = {bVar, bVar2, bVar3};
            $VALUES = bVarArr;
            $ENTRIES = C4609h0.e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49818a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.CONFIRM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.UNLOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f49818a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.settings2.model.PinViewModel$open$1", f = "PinViewModel.kt", l = {103}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49819a;

        /* JADX INFO: compiled from: MusicApp */
        @e(c = "com.apple.android.music.settings2.model.PinViewModel$open$1$pin$1", f = "PinViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends i implements p<G, Continuation<? super String>, Object> {
            public a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super String> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                return (String) L0.a().d(L0.f60511e, "-1");
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PinViewModel.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object value;
            b stage;
            int i10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = this.f49819a;
            if (i11 == 0) {
                r.b(obj);
                Xj.c cVar = Y.f13596a;
                Xj.b bVar = Xj.b.f26480b;
                a aVar2 = new a(2, null);
                this.f49819a = 1;
                obj = C1699g.f(bVar, aVar2, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            String str = (String) obj;
            PinViewModel pinViewModel = PinViewModel.this;
            pinViewModel.storedPin = str;
            j0 j0Var = pinViewModel._uiState;
            do {
                value = j0Var.getValue();
                a aVar3 = (a) value;
                stage = l.c(str, "-1") ? b.CREATE : b.UNLOCK;
                i10 = aVar3.f49816d + 1;
                l.g(stage, "stage");
            } while (!j0Var.compareAndSet(value, new a(true, stage, false, i10)));
            return Unit.f62964a;
        }
    }

    public PinViewModel() {
        y0 y0VarA = z0.a(new a(0));
        this._uiState = y0VarA;
        this.uiState = Q0.f(y0VarA);
        this.storedPin = "-1";
    }

    private final void close() {
        a value;
        this.pendingPin = null;
        j0<a> j0Var = this._uiState;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, a.a(value, null, false, 0, 10)));
    }

    public final void dismiss() {
        close();
    }

    public final x0<a> getUiState() {
        return this.uiState;
    }

    public final void onPinEntered(String pin, p308oi.a<Unit> onUnlocked) {
        a value;
        a aVar;
        a value2;
        a aVar2;
        a value3;
        a aVar3;
        l.g(pin, "pin");
        l.g(onUnlocked, "onUnlocked");
        int i10 = c.f49818a[this._uiState.getValue().f49814b.ordinal()];
        if (i10 == 1) {
            this.pendingPin = pin;
            j0<a> j0Var = this._uiState;
            do {
                value = j0Var.getValue();
                aVar = value;
            } while (!j0Var.compareAndSet(value, a.a(aVar, b.CONFIRM, false, aVar.f49816d + 1, 1)));
            return;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new n();
            }
            if (pin.equals(this.storedPin)) {
                close();
                onUnlocked.invoke();
                return;
            } else {
                j0<a> j0Var2 = this._uiState;
                do {
                    value3 = j0Var2.getValue();
                    aVar3 = value3;
                } while (!j0Var2.compareAndSet(value3, a.a(aVar3, null, true, aVar3.f49816d + 1, 3)));
                return;
            }
        }
        if (pin.equals(this.pendingPin)) {
            L0.a().h(L0.f60511e, pin);
            close();
            onUnlocked.invoke();
        } else {
            this.pendingPin = null;
            j0<a> j0Var3 = this._uiState;
            do {
                value2 = j0Var3.getValue();
                aVar2 = value2;
            } while (!j0Var3.compareAndSet(value2, a.a(aVar2, b.CREATE, true, aVar2.f49816d + 1, 1)));
        }
    }

    public final void open() {
        this.pendingPin = null;
        C1699g.c(c0.a(this), null, null, new d(null), 3);
    }
}
