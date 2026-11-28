package na;

import androidx.room.AbstractC2972f;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends AbstractC2972f<g> {
    @Override // androidx.room.AbstractC2972f
    public final void bind(p295o5.c statement, g gVar) {
        g entity = gVar;
        l.g(statement, "statement");
        l.g(entity, "entity");
        statement.J(1, null);
        throw null;
    }

    @Override // androidx.room.AbstractC2972f
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `channel_sequence` (`environment`,`sequenceNumber`) VALUES (?,?)";
    }
}
