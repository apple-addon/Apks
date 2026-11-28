package p507Y9;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.Container;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import pa.C21550e;
import sa.EnumC23134b;

/* JADX INFO: renamed from: Y9.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$onLocalQueueItemsAdded$1", m24904f = "WranglerPlayerController.kt", m24905l = {C13449BR.heroBGColor}, m24906m = "invokeSuspend")
public final class C7963n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f27270a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ContentItemProtobuf f27271b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7955f f27272c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ArrayList f27273d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f27274e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7963n(ContentItemProtobuf contentItemProtobuf, C7955f c7955f, ArrayList arrayList, int i10, Continuation continuation) {
        super(2, continuation);
        this.f27271b = contentItemProtobuf;
        this.f27272c = c7955f;
        this.f27273d = arrayList;
        this.f27274e = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7963n(this.f27271b, this.f27272c, this.f27273d, this.f27274e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7963n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f27270a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            EnumC23134b enumC23134b = EnumC23134b.Specified;
            enumC23134b.m29437n(this.f27271b.getIdentifier());
            C7955f c7955f = this.f27272c;
            C21550e c21550e = c7955f.f27190f;
            if (c21550e != null) {
                Container.ContainerType containerType = Container.ContainerType.UNKNOWN;
                String featureNameAtIndex = c7955f.f27189e.getFeatureNameAtIndex(this.f27274e);
                if (featureNameAtIndex == null) {
                    featureNameAtIndex = "";
                }
                this.f27270a = 1;
                if (c21550e.m28249g(containerType, this.f27273d, enumC23134b, featureNameAtIndex, this) == enumC18475a) {
                    return enumC18475a;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
