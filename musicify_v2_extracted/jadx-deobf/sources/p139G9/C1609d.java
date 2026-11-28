package p139G9;

import ai.C8537n;
import com.apple.android.music.mediaapi.models.anthem.AddOperation;
import com.apple.android.music.mediaapi.models.anthem.PositionType;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p222K9.C3250g;
import p793o8.AbstractC21129a;
import p793o8.AbstractC21134f;

/* JADX INFO: renamed from: G9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1609d {
    /* JADX INFO: renamed from: a */
    public static AbstractC21134f m2698a(int i10, String str) {
        if (i10 == PositionType.INVALID.getPosition() || i10 == PositionType.BEGINNING.getPosition()) {
            return AbstractC21134f.b.f68759a;
        }
        if (i10 == PositionType.END.getPosition()) {
            return AbstractC21134f.c.f68760a;
        }
        if (i10 != PositionType.AFTER_POSITION.getPosition()) {
            throw new IllegalArgumentException("Unsupported Position Type");
        }
        if (str != null) {
            return new AbstractC21134f.a(str);
        }
        throw new IllegalArgumentException("insertUUID must not be null when positionType is AFTER_POSITION");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static AddOperation m2699b(AbstractC21129a.a aVar) {
        Pair pairM2700c = m2700c(aVar.f68735d);
        int iIntValue = ((Number) pairM2700c.component1()).intValue();
        String str = (String) pairM2700c.component2();
        return new AddOperation(null, ((C3250g) aVar.f68734c).f10843e.getId(), null, aVar.f68732a, aVar.f68733b, iIntValue, str, "songs", 5, null);
    }

    /* JADX INFO: renamed from: c */
    public static Pair m2700c(AbstractC21134f position) {
        C19981l.m26525g(position, "position");
        if (position instanceof AbstractC21134f.b) {
            return new Pair(Integer.valueOf(PositionType.BEGINNING.getPosition()), null);
        }
        if (position instanceof AbstractC21134f.c) {
            return new Pair(Integer.valueOf(PositionType.END.getPosition()), null);
        }
        if (position instanceof AbstractC21134f.a) {
            return new Pair(Integer.valueOf(PositionType.AFTER_POSITION.getPosition()), ((AbstractC21134f.a) position).f68758a);
        }
        throw new C8537n();
    }
}
