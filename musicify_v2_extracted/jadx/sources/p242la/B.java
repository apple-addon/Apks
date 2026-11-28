package p242la;

import Gj.w;
import Nj.G;
import android.graphics.Color;
import com.apple.android.music.collection.mediaapi.controller.b;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.profiles2.ArtistViewModel;
import com.apple.android.music.utils.F;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.profiles2.ArtistContentKt$ArtistContent$1$2$1", f = "ArtistContent.kt", l = {}, m = "invokeSuspend")
public final class B extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f63473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f63474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArtistViewModel f63475c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(b bVar, MediaEntity mediaEntity, ArtistViewModel artistViewModel, Continuation<? super B> continuation) {
        super(2, continuation);
        this.f63473a = bVar;
        this.f63474b = mediaEntity;
        this.f63475c = artistViewModel;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new B(this.f63473a, this.f63474b, this.f63475c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((B) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        int color;
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        b bVar = this.f63473a;
        bVar.getClass();
        MediaEntity item = this.f63474b;
        l.g(item, "item");
        int i10 = C5319a.f63843k;
        b.a aVarS = bVar.s(item);
        Artwork artwork = aVarS != null ? aVarS.f38576a : null;
        String bgColor = artwork != null ? artwork.getBgColor() : null;
        Attributes attributes = item.getAttributes();
        String keyColor = attributes != null ? attributes.getKeyColor() : null;
        F.f51085a.getClass();
        if (keyColor == null) {
            color = -1;
        } else {
            if (!w.E(keyColor, "#", false)) {
                keyColor = "#".concat(keyColor);
            }
            try {
                color = Color.parseColor(keyColor);
            } catch (IllegalArgumentException unused) {
                color = -1;
            }
        }
        this.f63475c.updateColorScheme(C5319a.C0757a.a(bVar.f38570a, bgColor, Integer.valueOf(color)));
        return Unit.f62964a;
    }
}
