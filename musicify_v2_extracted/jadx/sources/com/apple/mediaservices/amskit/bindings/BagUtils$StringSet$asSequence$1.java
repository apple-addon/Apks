package com.apple.mediaservices.amskit.bindings;

import Fj.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.h;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.mediaservices.amskit.bindings.BagUtils$StringSet$asSequence$1", f = "BagUtils.kt", l = {54}, m = "invokeSuspend")
public final class BagUtils$StringSet$asSequence$1 extends h implements p<k<? super String>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BagUtils.StringSet this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BagUtils$StringSet$asSequence$1(BagUtils.StringSet stringSet, Continuation<? super BagUtils$StringSet$asSequence$1> continuation) {
        super(2, continuation);
        this.this$0 = stringSet;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BagUtils$StringSet$asSequence$1 bagUtils$StringSet$asSequence$1 = new BagUtils$StringSet$asSequence$1(this.this$0, continuation);
        bagUtils$StringSet$asSequence$1.L$0 = obj;
        return bagUtils$StringSet$asSequence$1;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0050 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004e -> B:14:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L21
            if (r1 != r2) goto L19
            java.lang.Object r1 = r5.L$2
            com.apple.mediaservices.amskit.bindings.BagUtils$StringSet$Iterator r1 = (com.apple.mediaservices.amskit.bindings.BagUtils.StringSet.Iterator) r1
            java.lang.Object r3 = r5.L$1
            com.apple.mediaservices.amskit.bindings.BagUtils$StringSet$Iterator r3 = (com.apple.mediaservices.amskit.bindings.BagUtils.StringSet.Iterator) r3
            java.lang.Object r4 = r5.L$0
            Fj.k r4 = (Fj.k) r4
            p020ai.r.b(r6)
            goto L51
        L19:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L21:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.L$0
            Fj.k r6 = (Fj.k) r6
            com.apple.mediaservices.amskit.bindings.BagUtils$StringSet r1 = r5.this$0
            com.apple.mediaservices.amskit.bindings.BagUtils$StringSet$Iterator r1 = com.apple.mediaservices.amskit.bindings.BagUtils.StringSet.access$begin(r1)
            com.apple.mediaservices.amskit.bindings.BagUtils$StringSet r3 = r5.this$0
            com.apple.mediaservices.amskit.bindings.BagUtils$StringSet$Iterator r3 = com.apple.mediaservices.amskit.bindings.BagUtils.StringSet.access$end(r3)
            r4 = r3
            r3 = r1
            r1 = r4
            r4 = r6
        L38:
            boolean r6 = r3.isEqual(r1)
            if (r6 != 0) goto L56
            java.lang.String r6 = r3.get()
            r5.L$0 = r4
            r5.L$1 = r3
            r5.L$2 = r1
            r5.label = r2
            fi.a r6 = r4.a(r6, r5)
            if (r6 != r0) goto L51
            return r0
        L51:
            com.apple.mediaservices.amskit.bindings.BagUtils$StringSet$Iterator r3 = r3.increment()
            goto L38
        L56:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.bindings.BagUtils$StringSet$asSequence$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // p308oi.p
    public final Object invoke(k<? super String> kVar, Continuation<? super Unit> continuation) {
        return ((BagUtils$StringSet$asSequence$1) create(kVar, continuation)).invokeSuspend(Unit.f62964a);
    }
}
