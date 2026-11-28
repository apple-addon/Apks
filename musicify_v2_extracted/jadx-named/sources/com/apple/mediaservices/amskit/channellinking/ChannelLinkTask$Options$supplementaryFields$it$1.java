package com.apple.mediaservices.amskit.channellinking;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p128Fj.AbstractC1462k;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LFj/k;", "", "", "<anonymous>", "(LFj/k;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$Options$supplementaryFields$it$1", m24904f = "ChannelLinkTask.kt", m24905l = {C13449BR.horizontalPaddingOverride}, m24906m = "invokeSuspend")
public final class ChannelLinkTask$Options$supplementaryFields$it$1 extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super String>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ChannelLinkTask.Options this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelLinkTask$Options$supplementaryFields$it$1(ChannelLinkTask.Options options, Continuation<? super ChannelLinkTask$Options$supplementaryFields$it$1> continuation) {
        super(2, continuation);
        this.this$0 = options;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChannelLinkTask$Options$supplementaryFields$it$1 channelLinkTask$Options$supplementaryFields$it$1 = new ChannelLinkTask$Options$supplementaryFields$it$1(this.this$0, continuation);
        channelLinkTask$Options$supplementaryFields$it$1.L$0 = obj;
        return channelLinkTask$Options$supplementaryFields$it$1;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0064 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0062 -> B:14:0x0065). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L21
            if (r1 != r2) goto L19
            java.lang.Object r1 = r5.L$2
            com.apple.mediaservices.amskit.bindings.StringSet$Iterator r1 = (com.apple.mediaservices.amskit.bindings.StringSet.Iterator) r1
            java.lang.Object r3 = r5.L$1
            com.apple.mediaservices.amskit.bindings.StringSet$Iterator r3 = (com.apple.mediaservices.amskit.bindings.StringSet.Iterator) r3
            java.lang.Object r4 = r5.L$0
            Fj.k r4 = (p128Fj.AbstractC1462k) r4
            ai.C8541r.m11034b(r6)
            goto L65
        L19:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L21:
            ai.C8541r.m11034b(r6)
            java.lang.Object r6 = r5.L$0
            Fj.k r6 = (p128Fj.AbstractC1462k) r6
            com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$Options r1 = r5.this$0
            com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r1 = r1.getInternal()
            com.apple.mediaservices.amskit.bindings.StringSet r1 = r1.getSupplementaryFields()
            com.apple.mediaservices.amskit.bindings.StringSet$Iterator r1 = r1.begin()
            com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$Options r3 = r5.this$0
            com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r3 = r3.getInternal()
            com.apple.mediaservices.amskit.bindings.StringSet r3 = r3.getSupplementaryFields()
            com.apple.mediaservices.amskit.bindings.StringSet$Iterator r3 = r3.end()
            r4 = r3
            r3 = r1
            r1 = r4
            r4 = r6
        L48:
            boolean r6 = r3.equals(r1)
            if (r6 != 0) goto L6a
            org.bytedeco.javacpp.BytePointer r6 = r3.get()
            java.lang.String r6 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r6)
            r5.L$0 = r4
            r5.L$1 = r3
            r5.L$2 = r1
            r5.label = r2
            fi.a r6 = r4.mo2501a(r6, r5)
            if (r6 != r0) goto L65
            return r0
        L65:
            com.apple.mediaservices.amskit.bindings.StringSet$Iterator r3 = r3.increment()
            goto L48
        L6a:
            kotlin.Unit r5 = kotlin.Unit.f64582a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$Options$supplementaryFields$it$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(AbstractC1462k<? super String> abstractC1462k, Continuation<? super Unit> continuation) {
        return ((ChannelLinkTask$Options$supplementaryFields$it$1) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
    }
}
