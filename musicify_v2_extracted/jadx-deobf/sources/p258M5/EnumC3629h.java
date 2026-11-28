package p258M5;

import com.google.android.gms.internal.measurement.C17167h0;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: M5.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3629h implements Executor {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC3629h[] $VALUES;
    public static final EnumC3629h INSTANCE;

    static {
        EnumC3629h enumC3629h = new EnumC3629h("INSTANCE", 0);
        INSTANCE = enumC3629h;
        EnumC3629h[] enumC3629hArr = {enumC3629h};
        $VALUES = enumC3629hArr;
        $ENTRIES = C17167h0.m21477e(enumC3629hArr);
    }

    public EnumC3629h() {
        throw null;
    }

    public static EnumC3629h valueOf(String str) {
        return (EnumC3629h) Enum.valueOf(EnumC3629h.class, str);
    }

    public static EnumC3629h[] values() {
        return (EnumC3629h[]) $VALUES.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        C19981l.m26525g(command, "command");
        command.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
