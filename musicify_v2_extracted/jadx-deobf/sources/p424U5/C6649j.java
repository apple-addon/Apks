package p424U5;

import androidx.room.AbstractC9487f;
import androidx.room.AbstractC9504w;
import kotlin.jvm.internal.C19981l;
import p389Sb.C6041e5;
import p790o5.InterfaceC21052c;
import p899ue.C23512a;

/* JADX INFO: renamed from: U5.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6649j implements InterfaceC6647h {

    /* JADX INFO: renamed from: a */
    public final AbstractC9504w f22426a;

    /* JADX INFO: renamed from: b */
    public final a f22427b = new a();

    /* JADX INFO: renamed from: U5.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9487f<C6646g> {
        @Override // androidx.room.AbstractC9487f
        public final void bind(InterfaceC21052c statement, C6646g c6646g) {
            C6646g entity = c6646g;
            C19981l.m26525g(statement, "statement");
            C19981l.m26525g(entity, "entity");
            statement.mo13840J(1, entity.f22421a);
            statement.mo13848y(2, entity.f22422b.longValue());
        }

        @Override // androidx.room.AbstractC9487f
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }
    }

    public C6649j(AbstractC9504w abstractC9504w) {
        this.f22426a = abstractC9504w;
    }

    @Override // p424U5.InterfaceC6647h
    /* JADX INFO: renamed from: a */
    public final void mo9010a(C6646g c6646g) {
        C23512a.m29830j(this.f22426a, false, true, new C6648i(this, 0, c6646g));
    }

    @Override // p424U5.InterfaceC6647h
    /* JADX INFO: renamed from: b */
    public final Long mo9011b(String str) {
        return (Long) C23512a.m29830j(this.f22426a, true, false, new C6041e5(str, 1));
    }
}
