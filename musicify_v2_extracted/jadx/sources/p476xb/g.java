package p476xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83748a = g.class.getSimpleName();

    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0078  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0096  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0078 -> B:21:0x007d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Enum a(java.util.ArrayList r9, p476xb.a r10, p150gi.c r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof p476xb.f
            if (r0 == 0) goto L13
            r0 = r11
            xb.f r0 = (p476xb.f) r0
            int r1 = r0.f83747j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f83747j = r1
            goto L18
        L13:
            xb.f r0 = new xb.f
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f83745g
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f83747j
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            xb.d r8 = r0.f83744f
            java.util.Iterator r9 = r0.f83743e
            kotlin.jvm.internal.B r10 = r0.f83742d
            xb.a r2 = r0.f83741c
            java.util.List r4 = r0.f83740b
            java.util.List r4 = (java.util.List) r4
            xb.g r5 = r0.f83739a
            p020ai.r.b(r11)
            r7 = r4
            r4 = r8
            r8 = r5
            r5 = r0
            r0 = r10
            r10 = r7
            goto L7d
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            p020ai.r.b(r11)
            kotlin.jvm.internal.B r11 = new kotlin.jvm.internal.B
            r11.<init>()
            java.util.Iterator r2 = r9.iterator()
            r7 = r10
            r10 = r9
            r9 = r2
            r2 = r0
            r0 = r7
        L54:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto La3
            java.lang.Object r4 = r9.next()
            xb.d r4 = (p476xb.d) r4
            r2.f83739a = r8
            r5 = r10
            java.util.List r5 = (java.util.List) r5
            r2.f83740b = r5
            r2.f83741c = r0
            r2.f83742d = r11
            r2.f83743e = r9
            r2.f83744f = r4
            r2.f83747j = r3
            java.lang.Object r5 = r4.a(r0, r2)
            if (r5 != r1) goto L78
            return r1
        L78:
            r7 = r0
            r0 = r11
            r11 = r5
            r5 = r2
            r2 = r7
        L7d:
            xb.d$a r11 = (xb.d.a) r11
            java.lang.String r6 = r8.f83748a
            java.util.Objects.toString(r4)
            java.util.Objects.toString(r11)
            com.apple.android.music.commerce.fragments.J r6 = r2.f83733e
            if (r6 == 0) goto L8e
            r6.invoke(r4, r11)
        L8e:
            xb.d$a r6 = xb.d.a.Failure
            if (r11 != r6) goto L96
            r10.size()
            return r11
        L96:
            xb.d$a r6 = xb.d.a.ReExecute
            if (r11 != r6) goto L9f
            java.util.Objects.toString(r4)
            r0.f62965a = r3
        L9f:
            r11 = r0
            r0 = r2
            r2 = r5
            goto L54
        La3:
            boolean r8 = r11.f62965a
            if (r8 == 0) goto Laa
            xb.d$a r8 = xb.d.a.ReExecute
            return r8
        Laa:
            xb.d$a r8 = xb.d.a.Success
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p476xb.g.a(java.util.ArrayList, xb.a, gi.c):java.lang.Enum");
    }
}
