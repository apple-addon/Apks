package com.google.protobuf;

import java.lang.reflect.Field;
import p118F9.C1357c;

/* JADX INFO: renamed from: com.google.protobuf.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17933C implements Comparable<C17933C> {

    /* JADX INFO: renamed from: a */
    public final Field f57095a;

    /* JADX INFO: renamed from: b */
    public final EnumC17937E f57096b;

    /* JADX INFO: renamed from: c */
    public final Class<?> f57097c;

    /* JADX INFO: renamed from: d */
    public final int f57098d;

    /* JADX INFO: renamed from: e */
    public final Field f57099e;

    /* JADX INFO: renamed from: f */
    public final int f57100f;

    /* JADX INFO: renamed from: g */
    public final boolean f57101g;

    /* JADX INFO: renamed from: h */
    public final boolean f57102h;

    /* JADX INFO: renamed from: j */
    public final C18010r0 f57103j;

    /* JADX INFO: renamed from: k */
    public final Field f57104k;

    /* JADX INFO: renamed from: l */
    public final Class<?> f57105l;

    /* JADX INFO: renamed from: x */
    public final Object f57106x;

    /* JADX INFO: renamed from: y */
    public final C17949K.e f57107y;

    /* JADX INFO: renamed from: com.google.protobuf.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f57108a;

        static {
            int[] iArr = new int[EnumC17937E.values().length];
            f57108a = iArr;
            try {
                iArr[EnumC17937E.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57108a[EnumC17937E.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57108a[EnumC17937E.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57108a[EnumC17937E.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C17933C(Field field, int i10, EnumC17937E enumC17937E, Class<?> cls, Field field2, int i11, boolean z10, boolean z11, C18010r0 c18010r0, Class<?> cls2, Object obj, C17949K.e eVar, Field field3) {
        this.f57095a = field;
        this.f57096b = enumC17937E;
        this.f57097c = cls;
        this.f57098d = i10;
        this.f57099e = field2;
        this.f57100f = i11;
        this.f57101g = z10;
        this.f57102h = z11;
        this.f57103j = c18010r0;
        this.f57105l = cls2;
        this.f57106x = obj;
        this.f57107y = eVar;
        this.f57104k = field3;
    }

    /* JADX INFO: renamed from: a */
    public static void m23140a(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "fieldNumber must be positive: "));
        }
    }

    /* JADX INFO: renamed from: e */
    public static C17933C m23141e(Field field, int i10, EnumC17937E enumC17937E, boolean z10) {
        m23140a(i10);
        C17949K.m23276a(field, "field");
        C17949K.m23276a(enumC17937E, "fieldType");
        if (enumC17937E == EnumC17937E.MESSAGE_LIST || enumC17937E == EnumC17937E.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new C17933C(field, i10, enumC17937E, null, null, 0, false, z10, null, null, null, null, null);
    }

    /* JADX INFO: renamed from: g */
    public static C17933C m23142g(Field field, int i10, Object obj, C17949K.e eVar) {
        C17949K.m23276a(obj, "mapDefaultEntry");
        m23140a(i10);
        C17949K.m23276a(field, "field");
        return new C17933C(field, i10, EnumC17937E.MAP, null, null, 0, false, true, null, null, obj, eVar, null);
    }

    /* JADX INFO: renamed from: n */
    public static C17933C m23143n(Field field, int i10, EnumC17937E enumC17937E, Field field2) {
        m23140a(i10);
        C17949K.m23276a(field, "field");
        C17949K.m23276a(enumC17937E, "fieldType");
        if (enumC17937E == EnumC17937E.MESSAGE_LIST || enumC17937E == EnumC17937E.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new C17933C(field, i10, enumC17937E, null, null, 0, false, false, null, null, null, null, field2);
    }

    /* JADX INFO: renamed from: o */
    public static C17933C m23144o(Field field, int i10, EnumC17937E enumC17937E, Class<?> cls) {
        m23140a(i10);
        C17949K.m23276a(field, "field");
        C17949K.m23276a(enumC17937E, "fieldType");
        C17949K.m23276a(cls, "messageClass");
        return new C17933C(field, i10, enumC17937E, cls, null, 0, false, false, null, null, null, null, null);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C17933C c17933c) {
        return this.f57098d - c17933c.f57098d;
    }
}
