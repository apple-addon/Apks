package com.google.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements Comparable<C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Field f55619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f55620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<?> f55621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Field f55623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f55624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f55625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f55626h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C4910r0 f55627j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Field f55628k;
    public final Class<?> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Object f55629x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final K.e f55630y;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55631a;

        static {
            int[] iArr = new int[E.values().length];
            f55631a = iArr;
            try {
                iArr[E.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55631a[E.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55631a[E.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f55631a[E.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C(Field field, int i10, E e10, Class<?> cls, Field field2, int i11, boolean z10, boolean z11, C4910r0 c4910r0, Class<?> cls2, Object obj, K.e eVar, Field field3) {
        this.f55619a = field;
        this.f55620b = e10;
        this.f55621c = cls;
        this.f55622d = i10;
        this.f55623e = field2;
        this.f55624f = i11;
        this.f55625g = z10;
        this.f55626h = z11;
        this.f55627j = c4910r0;
        this.l = cls2;
        this.f55629x = obj;
        this.f55630y = eVar;
        this.f55628k = field3;
    }

    public static void a(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(F9.c.a(i10, "fieldNumber must be positive: "));
        }
    }

    public static C e(Field field, int i10, E e10, boolean z10) {
        a(i10);
        K.a(field, "field");
        K.a(e10, "fieldType");
        if (e10 == E.MESSAGE_LIST || e10 == E.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new C(field, i10, e10, null, null, 0, false, z10, null, null, null, null, null);
    }

    public static C g(Field field, int i10, Object obj, K.e eVar) {
        K.a(obj, "mapDefaultEntry");
        a(i10);
        K.a(field, "field");
        return new C(field, i10, E.MAP, null, null, 0, false, true, null, null, obj, eVar, null);
    }

    public static C n(Field field, int i10, E e10, Field field2) {
        a(i10);
        K.a(field, "field");
        K.a(e10, "fieldType");
        if (e10 == E.MESSAGE_LIST || e10 == E.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new C(field, i10, e10, null, null, 0, false, false, null, null, null, null, field2);
    }

    public static C o(Field field, int i10, E e10, Class<?> cls) {
        a(i10);
        K.a(field, "field");
        K.a(e10, "fieldType");
        K.a(cls, "messageClass");
        return new C(field, i10, e10, cls, null, 0, false, false, null, null, null, null, null);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C c10) {
        return this.f55622d - c10.f55622d;
    }
}
