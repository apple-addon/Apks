package Q7;

import K.F;
import S.H;
import S.k1;
import S.t1;
import android.content.Context;
import com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl;
import com.apple.android.music.data.emoji.db.entities.EmojiSubGroup;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.MediaPlayerException;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import p291o1.L0;
import p466x0.C6739i0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15714c;

    public /* synthetic */ j(Object obj, int i10, Object obj2) {
        this.f15712a = i10;
        this.f15713b = obj;
        this.f15714c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f15713b;
        Object obj3 = this.f15714c;
        switch (this.f15712a) {
            case 0:
                Throwable th2 = (Throwable) obj;
                n.a aVar = n.f15730a;
                Objects.toString(th2);
                if ((th2 instanceof CancellationException) && (((CancellationException) th2).getCause() instanceof n.b)) {
                    n.f15730a.getClass();
                    n.a.a((R7.a) obj2, (Context) obj3);
                }
                return Unit.f62964a;
            case 1:
                MediaPlayerController.Listener it = (MediaPlayerController.Listener) obj;
                kotlin.jvm.internal.l.g(it, "it");
                MediaPlayerException mediaPlayerException = new MediaPlayerException(3, (Exception) obj2);
                Y9.f fVar = (Y9.f) obj3;
                String str = fVar.f26820a;
                Iterator it2 = fVar.f26822c.iterator();
                while (it2.hasNext()) {
                    ((MediaPlayerController.Listener) it2.next()).onPlaybackError(fVar, mediaPlayerException);
                }
                return Unit.f62964a;
            case 2:
                return EmojiSubGroupDao_Impl.update$lambda$3((EmojiSubGroupDao_Impl) obj2, (EmojiSubGroup) obj3, (p295o5.a) obj);
            case 3:
                L0 l10 = (L0) obj;
                if (l10 instanceof p153h0.a) {
                    ((F) obj2).invoke(((p153h0.a) l10).f58975L);
                } else {
                    if (!(l10 instanceof p153h0.d)) {
                        throw new IllegalStateException("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                    }
                    ((p153h0.d) l10).getClass();
                    ((h0.j.a) obj3).invoke(null);
                }
                return Boolean.TRUE;
            case 4:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                ((p299o9.c) obj2).f67102c.handle(_connection, (p299o9.f) obj3);
                return Unit.f62964a;
            default:
                ((C6739i0) obj2).f82616a.setValue(new H((k1) obj3, (t1) obj));
                return Unit.f62964a;
        }
    }
}
