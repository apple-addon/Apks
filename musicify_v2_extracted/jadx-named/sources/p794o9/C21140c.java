package p794o9;

import androidx.room.AbstractC9486e;
import androidx.room.AbstractC9487f;
import androidx.room.AbstractC9504w;
import com.apple.android.music.data.emoji.p584db.dao.C12327d;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0674W;
import p212K.C2947D;
import p343Q7.C4751j;
import p790o5.InterfaceC21052c;
import p899ue.C23512a;

/* JADX INFO: renamed from: o9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21140c implements InterfaceC21138a {

    /* JADX INFO: renamed from: a */
    public final AbstractC9504w f68774a;

    /* JADX INFO: renamed from: b */
    public final a f68775b = new a();

    /* JADX INFO: renamed from: c */
    public final b f68776c = new b();

    /* JADX INFO: renamed from: o9.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9487f<C21143f> {
        @Override // androidx.room.AbstractC9487f
        public final void bind(InterfaceC21052c statement, C21143f c21143f) {
            C21143f entity = c21143f;
            C19981l.m26525g(statement, "statement");
            C19981l.m26525g(entity, "entity");
            statement.mo13840J(1, entity.f68780a);
            statement.mo13840J(2, entity.f68781b);
            statement.mo13848y(3, entity.f68782c);
            statement.mo13848y(4, entity.f68783d);
            statement.mo13848y(5, entity.f68784e);
        }

        @Override // androidx.room.AbstractC9487f
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `CachedAudioAnalysis` (`id`,`json_value`,`source`,`timestamp`,`hasFades`) VALUES (?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: o9.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC9486e<C21143f> {
        @Override // androidx.room.AbstractC9486e
        public final void bind(InterfaceC21052c statement, C21143f c21143f) {
            C21143f entity = c21143f;
            C19981l.m26525g(statement, "statement");
            C19981l.m26525g(entity, "entity");
            statement.mo13840J(1, entity.f68780a);
        }

        @Override // androidx.room.AbstractC9486e
        public final String createQuery() {
            return "DELETE FROM `CachedAudioAnalysis` WHERE `id` = ?";
        }
    }

    public C21140c(AbstractC9504w abstractC9504w) {
        this.f68774a = abstractC9504w;
    }

    @Override // p794o9.InterfaceC21138a
    /* JADX INFO: renamed from: a */
    public final void mo27852a(C21143f... c21143fArr) {
        C23512a.m29830j(this.f68774a, false, true, new C21139b(this, 0, c21143fArr));
    }

    @Override // p794o9.InterfaceC21138a
    /* JADX INFO: renamed from: b */
    public final List<String> mo27853b() {
        return (List) C23512a.m29830j(this.f68774a, true, false, new C12327d(3));
    }

    @Override // p794o9.InterfaceC21138a
    /* JADX INFO: renamed from: c */
    public final void mo27854c(C21143f c21143f) {
        C23512a.m29830j(this.f68774a, false, true, new C4751j(this, 4, c21143f));
    }

    @Override // p794o9.InterfaceC21138a
    public final void clear() {
        C23512a.m29830j(this.f68774a, false, true, new C2947D(7));
    }

    @Override // p794o9.InterfaceC21138a
    /* JADX INFO: renamed from: d */
    public final C21143f mo27855d(String id2) {
        C19981l.m26525g(id2, "id");
        return (C21143f) C23512a.m29830j(this.f68774a, true, false, new C0674W(id2, 6));
    }
}
