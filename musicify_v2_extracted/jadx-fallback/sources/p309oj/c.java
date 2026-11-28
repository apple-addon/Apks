package p309oj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends Aj.C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Hi.AbstractC1220t f67427c;

    public c(Ei.InterfaceC1068a r4, p426uj.AbstractC6333z r5, p309oj.f r6) {
            r3 = this;
            if (r5 == 0) goto La
            r3.<init>(r5, r6)
            Hi.t r4 = (Hi.AbstractC1220t) r4
            r3.f67427c = r4
            return
        La:
            r3 = 2
            java.lang.String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            r5 = 3
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver"
            r0 = 1
            r1 = 0
            java.lang.String r2 = "receiverType"
            r5[r1] = r2
            r5[r0] = r6
            java.lang.String r6 = "<init>"
            r5[r3] = r6
            java.lang.String r3 = java.lang.String.format(r4, r5)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            r4.<init>(r3)
            throw r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            uj.z r1 = r2.getType()
            r0.append(r1)
            java.lang.String r1 = ": Ext {"
            r0.append(r1)
            Hi.t r2 = r2.f67427c
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
