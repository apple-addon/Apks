package p518zd;

/* JADX INFO: renamed from: zd.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class C7072m extends p518zd.T<java.lang.Enum<?>> implements p478xd.h {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bd.i f87416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Boolean f87417d;

    public C7072m(Bd.i r2, java.lang.Boolean r3) {
            r1 = this;
            java.lang.Class<java.lang.Enum<?>> r0 = r2.f1254a
            r1.<init>(r0)
            r1.f87416c = r2
            r1.f87417d = r3
            return
    }

    public static java.lang.Boolean o(java.lang.Class<?> r2, p164hd.InterfaceC5015i.d r3, boolean r4, java.lang.Boolean r5) {
            if (r3 != 0) goto L4
            r3 = 0
            goto L6
        L4:
            hd.i$c r3 = r3.f59204b
        L6:
            if (r3 != 0) goto L9
            goto L5a
        L9:
            hd.i$c r0 = p164hd.InterfaceC5015i.c.ANY
            if (r3 == r0) goto L5a
            hd.i$c r0 = p164hd.InterfaceC5015i.c.SCALAR
            if (r3 != r0) goto L12
            goto L5a
        L12:
            hd.i$c r5 = p164hd.InterfaceC5015i.c.STRING
            if (r3 == r5) goto L57
            hd.i$c r5 = p164hd.InterfaceC5015i.c.NATURAL
            if (r3 != r5) goto L1b
            goto L57
        L1b:
            boolean r5 = r3.a()
            if (r5 != 0) goto L54
            hd.i$c r5 = p164hd.InterfaceC5015i.c.ARRAY
            if (r3 != r5) goto L26
            goto L54
        L26:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.getName()
            if (r4 == 0) goto L31
            java.lang.String r4 = "class"
            goto L33
        L31:
            java.lang.String r4 = "property"
        L33:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported serialization shape ("
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = ") for Enum "
            r0.append(r3)
            r0.append(r2)
            java.lang.String r2 = ", not supported as "
            r0.append(r2)
            java.lang.String r2 = " annotation"
            java.lang.String r2 = J3.B.a(r0, r4, r2)
            r5.<init>(r2)
            throw r5
        L54:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            return r2
        L57:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            return r2
        L5a:
            return r5
    }

    @Override // p478xd.h
    public final p303od.l<?> a(p303od.w r3, p303od.c r4) throws p303od.i {
            r2 = this;
            java.lang.Class<T> r0 = r2.f87388a
            hd.i$d r3 = p518zd.U.k(r3, r4, r0)
            if (r3 == 0) goto L19
            r4 = 0
            java.lang.Boolean r1 = r2.f87417d
            java.lang.Boolean r3 = o(r0, r3, r4, r1)
            if (r3 == r1) goto L19
            zd.m r4 = new zd.m
            Bd.i r2 = r2.f87416c
            r4.<init>(r2, r3)
            return r4
        L19:
            return r2
    }

    @Override // p303od.l
    public final void f(java.lang.Object r3, com.fasterxml.jackson.core.f r4, p303od.w r5) throws java.io.IOException {
            r2 = this;
            java.lang.Enum r3 = (java.lang.Enum) r3
            java.lang.Boolean r0 = r2.f87417d
            if (r0 == 0) goto Lb
            boolean r0 = r0.booleanValue()
            goto L13
        Lb:
            od.v r0 = p303od.v.WRITE_ENUMS_USING_INDEX
            od.u r1 = r5.f67407a
            boolean r0 = r1.j(r0)
        L13:
            if (r0 == 0) goto L1d
            int r2 = r3.ordinal()
            r4.u(r2)
            return
        L1d:
            od.v r0 = p303od.v.WRITE_ENUMS_USING_TO_STRING
            od.u r5 = r5.f67407a
            boolean r5 = r5.j(r0)
            if (r5 == 0) goto L2f
            java.lang.String r2 = r3.toString()
            r4.o0(r2)
            return
        L2f:
            Bd.i r2 = r2.f87416c
            jd.e[] r2 = r2.f1255b
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r4.v0(r2)
            return
    }
}
