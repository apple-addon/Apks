package p011a9;

import H0.h;
import Nj.G;
import S.Z;
import U.E;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import p057cb.d1;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28890d;

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, int i10) {
        this.f28887a = i10;
        this.f28888b = obj;
        this.f28889c = obj2;
        this.f28890d = obj3;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f28887a) {
            case 0:
                E LazyColumn = (E) obj;
                kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                E.f(LazyColumn, null, new h(444138789, new l((String) this.f28888b, (h) this.f28889c, (i) this.f28890d), true), 3);
                return Unit.f62964a;
            case 1:
                E LazyColumn2 = (E) obj;
                kotlin.jvm.internal.l.g(LazyColumn2, "$this$LazyColumn");
                Z z10 = new Z(2);
                List list = (List) this.f28888b;
                LazyColumn2.b(list.size(), new d1.c(z10, list), new d1.d(list), new h(802480018, new d1.e(list, (Set) this.f28889c, (l) this.f28890d), true));
                return Unit.f62964a;
            default:
                return ConfigurationStore.awaitBagConfigWithTimeout$lambda$2((ConfigurationStore) this.f28888b, (p) this.f28889c, (G) this.f28890d, (Throwable) obj);
        }
    }
}
