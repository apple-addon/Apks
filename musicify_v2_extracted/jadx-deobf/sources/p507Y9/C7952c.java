package p507Y9;

import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9130B;
import androidx.lifecycle.InterfaceC9131C;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.room.C9507z;
import ba.C9906a;
import com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p298O4.C4386s;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: Y9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7952c implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27178a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f27179b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f27180c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f27181d;

    public /* synthetic */ C7952c(Object obj, Object obj2, Object obj3, int i10) {
        this.f27178a = i10;
        this.f27179b = obj;
        this.f27180c = obj2;
        this.f27181d = obj3;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f27178a) {
            case 0:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                C19981l.m26525g(listener, "listener");
                listener.onPlaybackStateChanged((C7955f) this.f27179b, C9906a.m14193f((PlaybackStateProtobuf) this.f27180c), C9906a.m14193f((PlaybackStateProtobuf) this.f27181d));
                return Unit.f64582a;
            case 1:
                InterfaceC9131C interfaceC9131C = (InterfaceC9131C) obj;
                FragmentNavigator fragmentNavigator = (FragmentNavigator) this.f27179b;
                ArrayList arrayList = fragmentNavigator.f32903f;
                ComponentCallbacksC9028o componentCallbacksC9028o = (ComponentCallbacksC9028o) this.f27180c;
                boolean z10 = false;
                if (arrayList == null || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (C19981l.m26521c(((Pair) it.next()).getFirst(), componentCallbacksC9028o.getTag())) {
                            z10 = true;
                        }
                    }
                }
                if (interfaceC9131C != null && !z10) {
                    AbstractC9187u lifecycle = componentCallbacksC9028o.getViewLifecycleOwner().getLifecycle();
                    if (lifecycle.mo12770b().m12827a(AbstractC9187u.b.CREATED)) {
                        lifecycle.mo12769a((InterfaceC9130B) fragmentNavigator.f32905h.invoke((C4386s) this.f27181d));
                    }
                }
                return Unit.f64582a;
            case 2:
                return EmojiGroupDao_Impl.getGroups$lambda$7((String) this.f27179b, (C9507z) this.f27180c, (EmojiGroupDao_Impl) this.f27181d, (InterfaceC21050a) obj);
            default:
                InterfaceC24253L clearAndSetSemantics = (InterfaceC24253L) obj;
                C19981l.m26525g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                Attributes attributes = ((MediaEntity) this.f27179b).getAttributes();
                C24249H.m30468h((attributes != null ? attributes.getValue() : null) + " " + ((String) this.f27180c) + " " + ((String) this.f27181d), clearAndSetSemantics);
                return Unit.f64582a;
        }
    }
}
