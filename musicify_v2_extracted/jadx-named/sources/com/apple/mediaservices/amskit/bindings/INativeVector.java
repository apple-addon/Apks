package com.apple.mediaservices.amskit.bindings;

import com.apple.android.music.library3.librarypin.C13019q;
import com.apple.android.music.playback.util.PlayerConstants;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p128Fj.AbstractC1462k;
import p803oi.InterfaceC21237p;
import p819pi.InterfaceC21665a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\u0015\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0002\u0010\u0007J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0096\u0002\u0082\u0001\u0002\n\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/INativeVector;", "T", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "at", "i", "(J)Ljava/lang/Object;", "iterator", "", "Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;", "Lcom/apple/mediaservices/amskit/bindings/StringSpan;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface INativeVector<T> extends Iterable<T>, InterfaceC21665a {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.INativeVector$iterator$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"T", "LFj/k;", "", "<anonymous>", "(LFj/k;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.INativeVector$iterator$1", m24904f = "IMutableNativeVector.kt", m24905l = {25}, m24906m = "invokeSuspend")
    public static final class C158121 extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super T>, Continuation<? super Unit>, Object> {
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ INativeVector<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158121(INativeVector<T> iNativeVector, Continuation<? super C158121> continuation) {
            super(2, continuation);
            this.this$0 = iNativeVector;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C158121 c158121 = new C158121(this.this$0, continuation);
            c158121.L$0 = obj;
            return c158121;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0031  */
        /* JADX WARN: Code duplicated, block: B:13:0x0045 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0043 -> B:14:0x0046). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                long r3 = r9.J$1
                long r5 = r9.J$0
                java.lang.Object r1 = r9.L$0
                Fj.k r1 = (p128Fj.AbstractC1462k) r1
                ai.C8541r.m11034b(r10)
                goto L46
            L15:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1d:
                ai.C8541r.m11034b(r10)
                java.lang.Object r10 = r9.L$0
                Fj.k r10 = (p128Fj.AbstractC1462k) r10
                com.apple.mediaservices.amskit.bindings.INativeVector<T> r1 = r9.this$0
                long r3 = r1.size()
                r5 = 0
                r1 = r10
            L2d:
                int r10 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r10 >= 0) goto L4a
                com.apple.mediaservices.amskit.bindings.INativeVector<T> r10 = r9.this$0
                java.lang.Object r10 = r10.mo19695at(r5)
                r9.L$0 = r1
                r9.J$0 = r5
                r9.J$1 = r3
                r9.label = r2
                fi.a r10 = r1.mo2501a(r10, r9)
                if (r10 != r0) goto L46
                return r0
            L46:
                r7 = 1
                long r5 = r5 + r7
                goto L2d
            L4a:
                kotlin.Unit r9 = kotlin.Unit.f64582a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.bindings.INativeVector.C158121.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(AbstractC1462k<? super T> abstractC1462k, Continuation<? super Unit> continuation) {
            return ((C158121) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: at */
    T mo19695at(long i10);

    @Override // java.lang.Iterable
    default Iterator<T> iterator() {
        return C13019q.m16764l(new C158121(this, null));
    }

    long size();
}
