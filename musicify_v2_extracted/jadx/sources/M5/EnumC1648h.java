package M5;

import com.google.android.gms.internal.measurement.C4609h0;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: M5.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1648h implements Executor {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC1648h[] $VALUES;
    public static final EnumC1648h INSTANCE;

    static {
        EnumC1648h enumC1648h = new EnumC1648h("INSTANCE", 0);
        INSTANCE = enumC1648h;
        EnumC1648h[] enumC1648hArr = {enumC1648h};
        $VALUES = enumC1648hArr;
        $ENTRIES = C4609h0.e(enumC1648hArr);
    }

    public EnumC1648h() {
        throw null;
    }

    public static EnumC1648h valueOf(String str) {
        return (EnumC1648h) Enum.valueOf(EnumC1648h.class, str);
    }

    public static EnumC1648h[] values() {
        return (EnumC1648h[]) $VALUES.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        kotlin.jvm.internal.l.g(command, "command");
        command.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
