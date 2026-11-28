package U5;

import S1.C2120o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: renamed from: U5.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2435i implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22142c;

    public /* synthetic */ C2435i(Object obj, int i10, Object obj2) {
        this.f22140a = i10;
        this.f22141b = obj;
        this.f22142c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f22140a) {
            case 0:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                ((C2436j) this.f22141b).f22144b.insert(_connection, (C2433g) this.f22142c);
                return Unit.f62964a;
            case 1:
                if (((AtomicBoolean) this.f22141b).compareAndSet(false, true)) {
                    ((Pj.c) this.f22142c).e(Unit.f62964a);
                }
                return Unit.f62964a;
            default:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                N8.c.b bVar = new N8.c.b();
                MediaEntity mediaEntity = (MediaEntity) this.f22141b;
                bVar.f13233a = mediaEntity.getId();
                bVar.f13234b = "ShelfItem";
                N8.c.C0128c c0128c = N8.c.Companion;
                int contentType = mediaEntity.getContentType();
                c0128c.getClass();
                bVar.f13235c = N8.c.C0128c.a(contentType);
                bVar.f13241i = mediaEntity.getKind();
                bVar.b(System.currentTimeMillis());
                bVar.f13240h = mediaEntity.getTitle();
                N8.d dVar = (N8.d) this.f22142c;
                if (dVar != null) {
                    dVar.k(bVar.a(), null);
                }
                return new C2120o(1);
        }
    }
}
