package p483X5;

import ai.C8541r;
import android.graphics.Bitmap;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p597d6.C18062k;
import p688i6.AbstractC19103h;
import p688i6.C19102g;
import p708j6.C19321g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: X5.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.RealImageLoader$executeMain$result$1", m24904f = "RealImageLoader.kt", m24905l = {C13449BR.imageHeight}, m24906m = "invokeSuspend")
public final class C7673l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super AbstractC19103h>, Object> {

    /* JADX INFO: renamed from: a */
    public int f26176a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19102g f26177b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7675n f26178c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19321g f26179d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC7664c f26180e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Bitmap f26181f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7673l(C19102g c19102g, C7675n c7675n, C19321g c19321g, InterfaceC7664c interfaceC7664c, Bitmap bitmap, Continuation<? super C7673l> continuation) {
        super(2, continuation);
        this.f26177b = c19102g;
        this.f26178c = c7675n;
        this.f26179d = c19321g;
        this.f26180e = interfaceC7664c;
        this.f26181f = bitmap;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7673l(this.f26177b, this.f26178c, this.f26179d, this.f26180e, this.f26181f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super AbstractC19103h> continuation) {
        return ((C7673l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f26176a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        ArrayList arrayList = this.f26178c.f26191i;
        boolean z10 = this.f26181f != null;
        C19102g c19102g = this.f26177b;
        C18062k c18062k = new C18062k(c19102g, arrayList, 0, c19102g, this.f26179d, this.f26180e, z10);
        this.f26176a = 1;
        Object objM24070b = c18062k.m24070b(c19102g, this);
        return objM24070b == enumC18475a ? enumC18475a : objM24070b;
    }
}
