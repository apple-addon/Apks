package p424U5;

import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p282N8.C3931c;
import p282N8.C3932d;
import p334Pj.C4677c;
import p379S1.C5712o;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;

/* JADX INFO: renamed from: U5.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6648i implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22423a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22424b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f22425c;

    public /* synthetic */ C6648i(Object obj, int i10, Object obj2) {
        this.f22423a = i10;
        this.f22424b = obj;
        this.f22425c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f22423a) {
            case 0:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                ((C6649j) this.f22424b).f22427b.insert(_connection, (C6646g) this.f22425c);
                return Unit.f64582a;
            case 1:
                if (((AtomicBoolean) this.f22424b).compareAndSet(false, true)) {
                    ((C4677c) this.f22425c).mo6950e(Unit.f64582a);
                }
                return Unit.f64582a;
            default:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                C3931c.b bVar = new C3931c.b();
                MediaEntity mediaEntity = (MediaEntity) this.f22424b;
                bVar.f13401a = mediaEntity.getId();
                bVar.f13402b = "ShelfItem";
                C3931c.c cVar = C3931c.Companion;
                int contentType = mediaEntity.getContentType();
                cVar.getClass();
                bVar.f13403c = C3931c.c.m6024a(contentType);
                bVar.f13409i = mediaEntity.getKind();
                bVar.m6023b(System.currentTimeMillis());
                bVar.f13408h = mediaEntity.getTitle();
                C3932d c3932d = (C3932d) this.f22425c;
                if (c3932d != null) {
                    c3932d.m6038k(bVar.m6022a(), null);
                }
                return new C5712o(1);
        }
    }
}
