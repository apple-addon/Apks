package G9;

import com.apple.android.music.mediaapi.models.anthem.AddOperation;
import com.apple.android.music.mediaapi.models.anthem.PositionType;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public static p298o8.f a(int i10, String str) {
        if (i10 == PositionType.INVALID.getPosition() || i10 == PositionType.BEGINNING.getPosition()) {
            return o8.f.b.f67085a;
        }
        if (i10 == PositionType.END.getPosition()) {
            return o8.f.c.f67086a;
        }
        if (i10 != PositionType.AFTER_POSITION.getPosition()) {
            throw new IllegalArgumentException("Unsupported Position Type");
        }
        if (str != null) {
            return new o8.f.a(str);
        }
        throw new IllegalArgumentException("insertUUID must not be null when positionType is AFTER_POSITION");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AddOperation b(p298o8.a.C0786a c0786a) {
        Pair pairC = c(c0786a.f67061d);
        int iIntValue = ((Number) pairC.component1()).intValue();
        String str = (String) pairC.component2();
        return new AddOperation(null, ((K9.g) c0786a.f67060c).f10721e.getId(), null, c0786a.f67058a, c0786a.f67059b, iIntValue, str, "songs", 5, null);
    }

    public static Pair c(p298o8.f position) {
        kotlin.jvm.internal.l.g(position, "position");
        if (position instanceof o8.f.b) {
            return new Pair(Integer.valueOf(PositionType.BEGINNING.getPosition()), null);
        }
        if (position instanceof o8.f.c) {
            return new Pair(Integer.valueOf(PositionType.END.getPosition()), null);
        }
        if (position instanceof o8.f.a) {
            return new Pair(Integer.valueOf(PositionType.AFTER_POSITION.getPosition()), ((o8.f.a) position).f67084a);
        }
        throw new p020ai.n();
    }
}
