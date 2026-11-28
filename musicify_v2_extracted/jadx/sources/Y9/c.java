package Y9;

import O4.C1808s;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.room.z;
import com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import p447w1.H;
import p447w1.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26816d;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, int i10) {
        this.f26813a = i10;
        this.f26814b = obj;
        this.f26815c = obj2;
        this.f26816d = obj3;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f26813a) {
            case 0:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                kotlin.jvm.internal.l.g(listener, "listener");
                listener.onPlaybackStateChanged((f) this.f26814b, p034ba.a.f((PlaybackStateProtobuf) this.f26815c), p034ba.a.f((PlaybackStateProtobuf) this.f26816d));
                return Unit.f62964a;
            case 1:
                C c10 = (C) obj;
                FragmentNavigator fragmentNavigator = (FragmentNavigator) this.f26814b;
                ArrayList arrayList = fragmentNavigator.f32410f;
                ComponentCallbacksC2867o componentCallbacksC2867o = (ComponentCallbacksC2867o) this.f26815c;
                boolean z10 = false;
                if (arrayList == null || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (kotlin.jvm.internal.l.c(((Pair) it.next()).getFirst(), componentCallbacksC2867o.getTag())) {
                            z10 = true;
                        }
                    }
                }
                if (c10 != null && !z10) {
                    AbstractC2922u lifecycle = componentCallbacksC2867o.getViewLifecycleOwner().getLifecycle();
                    if (lifecycle.b().a(AbstractC2922u.b.CREATED)) {
                        lifecycle.a((B) fragmentNavigator.f32412h.invoke((C1808s) this.f26816d));
                    }
                }
                return Unit.f62964a;
            case 2:
                return EmojiGroupDao_Impl.getGroups$lambda$7((String) this.f26814b, (z) this.f26815c, (EmojiGroupDao_Impl) this.f26816d, (p295o5.a) obj);
            default:
                L clearAndSetSemantics = (L) obj;
                kotlin.jvm.internal.l.g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                Attributes attributes = ((MediaEntity) this.f26814b).getAttributes();
                H.h((attributes != null ? attributes.getValue() : null) + " " + ((String) this.f26815c) + " " + ((String) this.f26816d), clearAndSetSemantics);
                return Unit.f62964a;
        }
    }
}
