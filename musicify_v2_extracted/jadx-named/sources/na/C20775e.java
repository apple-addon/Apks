package na;

import androidx.room.AbstractC9487f;
import kotlin.jvm.internal.C19981l;
import p790o5.InterfaceC21052c;

/* JADX INFO: renamed from: na.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20775e extends AbstractC9487f<C20777g> {
    @Override // androidx.room.AbstractC9487f
    public final void bind(InterfaceC21052c statement, C20777g c20777g) {
        C20777g entity = c20777g;
        C19981l.m26525g(statement, "statement");
        C19981l.m26525g(entity, "entity");
        statement.mo13840J(1, null);
        throw null;
    }

    @Override // androidx.room.AbstractC9487f
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `channel_sequence` (`environment`,`sequenceNumber`) VALUES (?,?)";
    }
}
