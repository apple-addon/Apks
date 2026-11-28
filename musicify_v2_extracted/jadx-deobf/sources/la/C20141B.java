package la;

import ai.C8541r;
import android.graphics.Color;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.profiles2.ArtistViewModel;
import com.apple.android.music.utils.C15493F;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: la.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistContentKt$ArtistContent$1$2$1", m24904f = "ArtistContent.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C20141B extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10746b f65098a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f65099b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArtistViewModel f65100c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20141B(C10746b c10746b, MediaEntity mediaEntity, ArtistViewModel artistViewModel, Continuation<? super C20141B> continuation) {
        super(2, continuation);
        this.f65098a = c10746b;
        this.f65099b = mediaEntity;
        this.f65100c = artistViewModel;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20141B(this.f65098a, this.f65099b, this.f65100c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20141B) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        int color;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C10746b c10746b = this.f65098a;
        c10746b.getClass();
        MediaEntity item = this.f65099b;
        C19981l.m26525g(item, "item");
        int i10 = C20215a.f65477k;
        C10746b.a aVarM15429s = c10746b.m15429s(item);
        Artwork artwork = aVarM15429s != null ? aVarM15429s.f39745a : null;
        String bgColor = artwork != null ? artwork.getBgColor() : null;
        Attributes attributes = item.getAttributes();
        String keyColor = attributes != null ? attributes.getKeyColor() : null;
        C15493F.f52463a.getClass();
        if (keyColor == null) {
            color = -1;
        } else {
            if (!C1732w.m2973E(keyColor, "#", false)) {
                keyColor = "#".concat(keyColor);
            }
            try {
                color = Color.parseColor(keyColor);
            } catch (IllegalArgumentException unused) {
                color = -1;
            }
        }
        this.f65100c.updateColorScheme(C20215a.a.m26708a(c10746b.f39739a, bgColor, Integer.valueOf(color)));
        return Unit.f64582a;
    }
}
