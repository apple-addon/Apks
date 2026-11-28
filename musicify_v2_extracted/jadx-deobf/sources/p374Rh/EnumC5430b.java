package p374Rh;

import java.util.ArrayList;
import java.util.List;
import p083Dh.InterfaceC0875g;
import p083Dh.InterfaceC0877i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Rh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC5430b implements InterfaceC0877i<List<Object>>, InterfaceC0875g<Object, List<Object>> {
    private static final /* synthetic */ EnumC5430b[] $VALUES;
    public static final EnumC5430b INSTANCE;

    static {
        EnumC5430b enumC5430b = new EnumC5430b("INSTANCE", 0);
        INSTANCE = enumC5430b;
        $VALUES = new EnumC5430b[]{enumC5430b};
    }

    public EnumC5430b() {
        throw null;
    }

    public static EnumC5430b valueOf(String str) {
        return (EnumC5430b) Enum.valueOf(EnumC5430b.class, str);
    }

    public static EnumC5430b[] values() {
        return (EnumC5430b[]) $VALUES.clone();
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public final List<Object> mo32311apply(Object obj) throws Throwable {
        return new ArrayList();
    }

    @Override // p083Dh.InterfaceC0877i
    public final List<Object> get() throws Throwable {
        return new ArrayList();
    }
}
