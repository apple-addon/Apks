package p548a9;

import com.apple.android.music.storeapi.stores.ConfigurationStore;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p292Nj.InterfaceC4052G;
import p377S.C5570Z;
import p418U.InterfaceC6502E;
import p581cb.C10229d1;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: a9.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8453j implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29297a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f29298b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f29299c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f29300d;

    public /* synthetic */ C8453j(Object obj, Object obj2, Object obj3, int i10) {
        this.f29297a = i10;
        this.f29298b = obj;
        this.f29299c = obj2;
        this.f29300d = obj3;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f29297a) {
            case 0:
                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(444138789, new C8455l((String) this.f29298b, (C1852h) this.f29299c, (C8452i) this.f29300d), true), 3);
                return Unit.f64582a;
            case 1:
                InterfaceC6502E LazyColumn2 = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyColumn2, "$this$LazyColumn");
                C5570Z c5570z = new C5570Z(2);
                List list = (List) this.f29298b;
                LazyColumn2.mo8745b(list.size(), new C10229d1.c(c5570z, list), new C10229d1.d(list), new C1852h(802480018, new C10229d1.e(list, (Set) this.f29299c, (InterfaceC21233l) this.f29300d), true));
                return Unit.f64582a;
            default:
                return ConfigurationStore.awaitBagConfigWithTimeout$lambda$2((ConfigurationStore) this.f29298b, (InterfaceC21237p) this.f29299c, (InterfaceC4052G) this.f29300d, (Throwable) obj);
        }
    }
}
