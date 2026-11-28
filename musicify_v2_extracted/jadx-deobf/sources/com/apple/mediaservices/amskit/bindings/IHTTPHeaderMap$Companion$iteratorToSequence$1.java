package com.apple.mediaservices.amskit.bindings;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p128Fj.AbstractC1462k;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m26487d2 = {"LFj/k;", "Lkotlin/Pair;", "", "", "<anonymous>", "(LFj/k;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion$iteratorToSequence$1", m24904f = "EncodeHttpRequestBindings.kt", m24905l = {C13449BR.hideSeparator}, m24906m = "invokeSuspend")
public final class IHTTPHeaderMap$Companion$iteratorToSequence$1 extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super Pair<? extends String, ? extends String>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ IHTTPHeaderMap.Iterator $begin;
    final /* synthetic */ IHTTPHeaderMap.Iterator $end;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IHTTPHeaderMap$Companion$iteratorToSequence$1(IHTTPHeaderMap.Iterator iterator, IHTTPHeaderMap.Iterator iterator2, Continuation<? super IHTTPHeaderMap$Companion$iteratorToSequence$1> continuation) {
        super(2, continuation);
        this.$begin = iterator;
        this.$end = iterator2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IHTTPHeaderMap$Companion$iteratorToSequence$1 iHTTPHeaderMap$Companion$iteratorToSequence$1 = new IHTTPHeaderMap$Companion$iteratorToSequence$1(this.$begin, this.$end, continuation);
        iHTTPHeaderMap$Companion$iteratorToSequence$1.L$0 = obj;
        return iHTTPHeaderMap$Companion$iteratorToSequence$1;
    }

    @Override // p803oi.InterfaceC21237p
    public /* bridge */ /* synthetic */ Object invoke(AbstractC1462k<? super Pair<? extends String, ? extends String>> abstractC1462k, Continuation<? super Unit> continuation) {
        return invoke2((AbstractC1462k<? super Pair<String, String>>) abstractC1462k, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0042 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0040 -> B:14:0x0043). Please report as a decompilation issue!!! */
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
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L12
            java.lang.Object r1 = r5.L$0
            Fj.k r1 = (p128Fj.AbstractC1462k) r1
            ai.C8541r.m11034b(r6)
            r6 = r1
            goto L43
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            ai.C8541r.m11034b(r6)
            java.lang.Object r6 = r5.L$0
            Fj.k r6 = (p128Fj.AbstractC1462k) r6
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Iterator r1 = r5.$begin
        L23:
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Iterator r3 = r5.$end
            boolean r3 = r1.isEqual(r3)
            if (r3 != 0) goto L4a
            java.lang.String r3 = r1.first()
            java.lang.String r1 = r1.second()
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r3, r1)
            r5.L$0 = r6
            r5.label = r2
            fi.a r1 = r6.mo2501a(r4, r5)
            if (r1 != r0) goto L43
            return r0
        L43:
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Iterator r1 = r5.$begin
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Iterator r1 = r1.increment()
            goto L23
        L4a:
            kotlin.Unit r5 = kotlin.Unit.f64582a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion$iteratorToSequence$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(AbstractC1462k<? super Pair<String, String>> abstractC1462k, Continuation<? super Unit> continuation) {
        return ((IHTTPHeaderMap$Companion$iteratorToSequence$1) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
    }
}
