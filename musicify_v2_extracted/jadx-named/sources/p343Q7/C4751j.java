package p343Q7;

import android.content.Context;
import com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao_Impl;
import com.apple.android.music.data.emoji.p584db.entities.EmojiSubGroup;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.MediaPlayerException;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C2951F;
import p364R7.C5034a;
import p377S.C5533H;
import p377S.C5604k1;
import p377S.InterfaceC5631t1;
import p507Y9.C7955f;
import p662h0.C18844a;
import p662h0.C18847d;
import p662h0.C18853j;
import p786o1.InterfaceC20971L0;
import p790o5.InterfaceC21050a;
import p794o9.C21140c;
import p794o9.C21143f;
import p803oi.InterfaceC21233l;
import p941x0.C24816i0;

/* JADX INFO: renamed from: Q7.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4751j implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15908a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15909b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15910c;

    public /* synthetic */ C4751j(Object obj, int i10, Object obj2) {
        this.f15908a = i10;
        this.f15909b = obj;
        this.f15910c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f15909b;
        Object obj3 = this.f15910c;
        switch (this.f15908a) {
            case 0:
                Throwable th2 = (Throwable) obj;
                C4755n.a aVar = C4755n.f15926a;
                Objects.toString(th2);
                if ((th2 instanceof CancellationException) && (((CancellationException) th2).getCause() instanceof C4755n.b)) {
                    C4755n.f15926a.getClass();
                    C4755n.a.m7035a((C5034a) obj2, (Context) obj3);
                }
                return Unit.f64582a;
            case 1:
                MediaPlayerController.Listener it = (MediaPlayerController.Listener) obj;
                C19981l.m26525g(it, "it");
                MediaPlayerException mediaPlayerException = new MediaPlayerException(3, (Exception) obj2);
                C7955f c7955f = (C7955f) obj3;
                String str = c7955f.f27185a;
                Iterator it2 = c7955f.f27187c.iterator();
                while (it2.hasNext()) {
                    ((MediaPlayerController.Listener) it2.next()).onPlaybackError(c7955f, mediaPlayerException);
                }
                return Unit.f64582a;
            case 2:
                return EmojiSubGroupDao_Impl.update$lambda$3((EmojiSubGroupDao_Impl) obj2, (EmojiSubGroup) obj3, (InterfaceC21050a) obj);
            case 3:
                InterfaceC20971L0 interfaceC20971L0 = (InterfaceC20971L0) obj;
                if (interfaceC20971L0 instanceof C18844a) {
                    ((C2951F) obj2).invoke(((C18844a) interfaceC20971L0).f60535L);
                } else {
                    if (!(interfaceC20971L0 instanceof C18847d)) {
                        throw new IllegalStateException("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                    }
                    ((C18847d) interfaceC20971L0).getClass();
                    ((C18853j.a) obj3).invoke(null);
                }
                return Boolean.TRUE;
            case 4:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                ((C21140c) obj2).f68776c.handle(_connection, (C21143f) obj3);
                return Unit.f64582a;
            default:
                ((C24816i0) obj2).f84462a.setValue(new C5533H((C5604k1) obj3, (InterfaceC5631t1) obj));
                return Unit.f64582a;
        }
    }
}
