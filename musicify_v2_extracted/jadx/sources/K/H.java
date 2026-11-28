package K;

import com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.playback.controller.MediaPlayerController;
import java.util.List;
import kotlin.Unit;
import p024b0.T1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9454c;

    public /* synthetic */ H(Object obj, int i10, Object obj2) {
        this.f9452a = i10;
        this.f9453b = obj;
        this.f9454c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f9454c;
        Object obj3 = this.f9453b;
        switch (this.f9452a) {
            case 0:
                X0.c cVar = (X0.c) obj;
                cVar.Z1();
                X0.e.A(cVar, (V0.X) obj3, (V0.i0) obj2, 0.0f, null, null, 0, 60);
                return Unit.f62964a;
            case 1:
                Boolean bool = (Boolean) obj;
                ((kotlin.jvm.internal.B) obj3).f62965a = bool.booleanValue();
                ((p308oi.l) obj2).invoke(bool);
                return Unit.f62964a;
            case 2:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                kotlin.jvm.internal.l.g(listener, "listener");
                listener.onPlaybackQueueChanged((Y9.f) obj3, (List) obj2);
                return Unit.f62964a;
            case 3:
                p507z1.Q q2 = (p507z1.Q) obj;
                T1 t9 = (T1) obj3;
                if (t9 != null) {
                    t9.f34376a.setValue(q2);
                }
                p308oi.l lVar = (p308oi.l) obj2;
                if (lVar != null) {
                    lVar.invoke(q2);
                }
                return Unit.f62964a;
            case 4:
                return EmojiSubGroupDao_Impl.insert$lambda$1((EmojiSubGroupDao_Impl) obj3, (List) obj2, (p295o5.a) obj);
            case 5:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                int i10 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                Boolean bool2 = (Boolean) ((InterfaceC7000t0) obj3).getValue();
                bool2.booleanValue();
                ((InterfaceC7000t0) obj2).setValue(bool2);
                return new LibraryComposeContentFragment.C3672h();
            default:
                ((p308oi.p) obj3).invoke((Long) obj, (Long) obj2);
                return Unit.f62964a;
        }
    }
}
