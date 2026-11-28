package p355Qj;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4868i implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object[] f16316a;

    /* JADX INFO: renamed from: Qj.i$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1", m24904f = "Builders.kt", m24905l = {110}, m24906m = "collect")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f16317a;

        /* JADX INFO: renamed from: b */
        public int f16318b;

        /* JADX INFO: renamed from: d */
        public C4868i f16320d;

        /* JADX INFO: renamed from: e */
        public InterfaceC4866h f16321e;

        /* JADX INFO: renamed from: f */
        public int f16322f;

        /* JADX INFO: renamed from: g */
        public int f16323g;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16317a = obj;
            this.f16318b |= Integer.MIN_VALUE;
            return C4868i.this.collect(null, this);
        }
    }

    public C4868i(Object[] objArr) {
        this.f16316a = objArr;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005a -> B:20:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p355Qj.InterfaceC4864g
    public final java.lang.Object collect(p355Qj.InterfaceC4866h<? super java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p355Qj.C4868i.a
            if (r0 == 0) goto L13
            r0 = r8
            Qj.i$a r0 = (p355Qj.C4868i.a) r0
            int r1 = r0.f16318b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16318b = r1
            goto L18
        L13:
            Qj.i$a r0 = new Qj.i$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f16317a
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f16318b
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r6 = r0.f16323g
            int r7 = r0.f16322f
            Qj.h r2 = r0.f16321e
            Qj.i r4 = r0.f16320d
            ai.C8541r.m11034b(r8)
            r8 = r2
            goto L5c
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            ai.C8541r.m11034b(r8)
            java.lang.Object[] r8 = r6.f16316a
            int r8 = r8.length
            r2 = 0
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
        L43:
            if (r2 >= r6) goto L60
            java.lang.Object[] r4 = r7.f16316a
            r4 = r4[r2]
            r0.f16320d = r7
            r0.f16321e = r8
            r0.f16322f = r2
            r0.f16323g = r6
            r0.f16318b = r3
            java.lang.Object r4 = r8.emit(r4, r0)
            if (r4 != r1) goto L5a
            return r1
        L5a:
            r4 = r7
            r7 = r2
        L5c:
            int r2 = r7 + 1
            r7 = r4
            goto L43
        L60:
            kotlin.Unit r6 = kotlin.Unit.f64582a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p355Qj.C4868i.collect(Qj.h, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
