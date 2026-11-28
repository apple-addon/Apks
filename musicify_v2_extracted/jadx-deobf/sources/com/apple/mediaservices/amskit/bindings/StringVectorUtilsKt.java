package com.apple.mediaservices.amskit.bindings;

import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p128Fj.AbstractC1462k;
import p128Fj.C1463l;
import p128Fj.InterfaceC1460i;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/StringVector;", "LFj/i;", "", "asSequence", "(Lcom/apple/mediaservices/amskit/bindings/StringVector;)LFj/i;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class StringVectorUtilsKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt$asSequence$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LFj/k;", "", "", "<anonymous>", "(LFj/k;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt$asSequence$1", m24904f = "StringVectorUtils.kt", m24905l = {11}, m24906m = "invokeSuspend")
    public static final class C158321 extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super String>, Continuation<? super Unit>, Object> {
        final /* synthetic */ StringVector $this_asSequence;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158321(StringVector stringVector, Continuation<? super C158321> continuation) {
            super(2, continuation);
            this.$this_asSequence = stringVector;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C158321 c158321 = new C158321(this.$this_asSequence, continuation);
            c158321.L$0 = obj;
            return c158321;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x003e  */
        /* JADX WARN: Code duplicated, block: B:13:0x0044  */
        /* JADX WARN: Code duplicated, block: B:15:0x004a  */
        /* JADX WARN: Code duplicated, block: B:18:0x005a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0060  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0058 -> B:19:0x005b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x0060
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
                com.apple.mediaservices.amskit.bindings.StringVector$Iterator r1 = (com.apple.mediaservices.amskit.bindings.StringVector.Iterator) r1
                java.lang.Object r3 = r5.L$1
                com.apple.mediaservices.amskit.bindings.StringVector$Iterator r3 = (com.apple.mediaservices.amskit.bindings.StringVector.Iterator) r3
                java.lang.Object r4 = r5.L$0
                Fj.k r4 = (p128Fj.AbstractC1462k) r4
                ai.C8541r.m11034b(r6)
                goto L5b
            L19:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L21:
                ai.C8541r.m11034b(r6)
                java.lang.Object r6 = r5.L$0
                Fj.k r6 = (p128Fj.AbstractC1462k) r6
                com.apple.mediaservices.amskit.bindings.StringVector r1 = r5.$this_asSequence
                com.apple.mediaservices.amskit.bindings.StringVector$Iterator r1 = r1.begin()
                com.apple.mediaservices.amskit.bindings.StringVector r3 = r5.$this_asSequence
                com.apple.mediaservices.amskit.bindings.StringVector$Iterator r3 = r3.end()
                r4 = r3
                r3 = r1
                r1 = r4
                r4 = r6
            L38:
                boolean r6 = r3.equals(r1)
                if (r6 != 0) goto L60
                org.bytedeco.javacpp.BytePointer r6 = r3.get()
                if (r6 == 0) goto L4a
                java.lang.String r6 = r6.getString()
                if (r6 != 0) goto L4c
            L4a:
                java.lang.String r6 = ""
            L4c:
                r5.L$0 = r4
                r5.L$1 = r3
                r5.L$2 = r1
                r5.label = r2
                fi.a r6 = r4.mo2501a(r6, r5)
                if (r6 != r0) goto L5b
                return r0
            L5b:
                com.apple.mediaservices.amskit.bindings.StringVector$Iterator r3 = r3.increment()
                goto L38
            L60:
                kotlin.Unit r5 = kotlin.Unit.f64582a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt.C158321.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(AbstractC1462k<? super String> abstractC1462k, Continuation<? super Unit> continuation) {
            return ((C158321) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    public static final InterfaceC1460i<String> asSequence(StringVector stringVector) {
        C19981l.m26525g(stringVector, "<this>");
        return new C1463l(new C158321(stringVector, null));
    }
}
