package na;

import androidx.room.AbstractC2972f;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends AbstractC2972f<a> {
    @Override // androidx.room.AbstractC2972f
    public final void bind(p295o5.c statement, a aVar) {
        a entity = aVar;
        l.g(statement, "statement");
        l.g(entity, "entity");
        statement.J(1, null);
        throw null;
    }

    @Override // androidx.room.AbstractC2972f
    public final String createQuery() {
        return "INSERT OR IGNORE INTO `channel_checkpoints` (`environment`,`appId`,`channelId`,`checkpoint`) VALUES (?,?,?,?)";
    }
}
