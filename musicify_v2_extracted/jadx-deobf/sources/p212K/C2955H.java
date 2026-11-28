package p212K;

import com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao_Impl;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.playback.controller.MediaPlayerController;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p438V0.C6997i0;
import p438V0.InterfaceC6977X;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p507Y9.C7955f;
import p558b0.C9639T1;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;
import p985z1.C25659Q;

/* JADX INFO: renamed from: K.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2955H implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9564a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9565b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9566c;

    public /* synthetic */ C2955H(Object obj, int i10, Object obj2) {
        this.f9564a = i10;
        this.f9565b = obj;
        this.f9566c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f9566c;
        Object obj3 = this.f9565b;
        switch (this.f9564a) {
            case 0:
                InterfaceC7566c interfaceC7566c = (InterfaceC7566c) obj;
                interfaceC7566c.mo10035Z1();
                InterfaceC7568e.m10036A(interfaceC7566c, (InterfaceC6977X) obj3, (C6997i0) obj2, 0.0f, null, null, 0, 60);
                return Unit.f64582a;
            case 1:
                Boolean bool = (Boolean) obj;
                ((C19960B) obj3).f64583a = bool.booleanValue();
                ((InterfaceC21233l) obj2).invoke(bool);
                return Unit.f64582a;
            case 2:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                C19981l.m26525g(listener, "listener");
                listener.onPlaybackQueueChanged((C7955f) obj3, (List) obj2);
                return Unit.f64582a;
            case 3:
                C25659Q c25659q = (C25659Q) obj;
                C9639T1 c9639t1 = (C9639T1) obj3;
                if (c9639t1 != null) {
                    c9639t1.f34903a.setValue(c25659q);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) obj2;
                if (interfaceC21233l != null) {
                    interfaceC21233l.invoke(c25659q);
                }
                return Unit.f64582a;
            case 4:
                return EmojiSubGroupDao_Impl.insert$lambda$1((EmojiSubGroupDao_Impl) obj3, (List) obj2, (InterfaceC21050a) obj);
            case 5:
                C25549S DisposableEffect = (C25549S) obj;
                int i10 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                Boolean bool2 = (Boolean) ((InterfaceC25623t0) obj3).getValue();
                bool2.booleanValue();
                ((InterfaceC25623t0) obj2).setValue(bool2);
                return new LibraryComposeContentFragment.C12917h();
            default:
                ((InterfaceC21237p) obj3).invoke((Long) obj, (Long) obj2);
                return Unit.f64582a;
        }
    }
}
