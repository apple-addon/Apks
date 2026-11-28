package androidx.paging;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import p402T4.EnumC6285D;

/* JADX INFO: renamed from: androidx.paging.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9280B {

    /* JADX INFO: renamed from: a */
    public AbstractC9345x f32942a;

    /* JADX INFO: renamed from: b */
    public AbstractC9345x f32943b;

    /* JADX INFO: renamed from: c */
    public AbstractC9345x f32944c;

    /* JADX INFO: renamed from: androidx.paging.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32945a;

        static {
            int[] iArr = new int[EnumC6285D.values().length];
            try {
                iArr[EnumC6285D.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6285D.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6285D.PREPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32945a = iArr;
        }
    }

    public C9280B() {
        AbstractC9345x.c cVar = AbstractC9345x.c.f33377c;
        this.f32942a = cVar;
        this.f32943b = cVar;
        this.f32944c = cVar;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC9345x m13120a(EnumC6285D loadType) {
        C19981l.m26525g(loadType, "loadType");
        int i10 = a.f32945a[loadType.ordinal()];
        if (i10 == 1) {
            return this.f32942a;
        }
        if (i10 == 2) {
            return this.f32944c;
        }
        if (i10 == 3) {
            return this.f32943b;
        }
        throw new C8537n();
    }

    /* JADX INFO: renamed from: b */
    public final void m13121b(EnumC6285D type, AbstractC9345x state) {
        C19981l.m26525g(type, "type");
        C19981l.m26525g(state, "state");
        int i10 = a.f32945a[type.ordinal()];
        if (i10 == 1) {
            this.f32942a = state;
        } else if (i10 == 2) {
            this.f32944c = state;
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            this.f32943b = state;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m13122c(C9346y states) {
        C19981l.m26525g(states, "states");
        this.f32942a = states.f33379a;
        this.f32944c = states.f33381c;
        this.f32943b = states.f33380b;
    }

    /* JADX INFO: renamed from: d */
    public final C9346y m13123d() {
        return new C9346y(this.f32942a, this.f32943b, this.f32944c);
    }
}
