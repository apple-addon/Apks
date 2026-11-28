package Ei;

import java.util.Collection;

/* JADX INFO: renamed from: Ei.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1069b extends InterfaceC1068a, A {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Ei.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a DECLARATION;
        public static final a DELEGATION;
        public static final a FAKE_OVERRIDE;
        public static final a SYNTHESIZED;

        static {
            a aVar = new a("DECLARATION", 0);
            DECLARATION = aVar;
            a aVar2 = new a("FAKE_OVERRIDE", 1);
            FAKE_OVERRIDE = aVar2;
            a aVar3 = new a("DELEGATION", 2);
            DELEGATION = aVar3;
            a aVar4 = new a("SYNTHESIZED", 3);
            SYNTHESIZED = aVar4;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    void C0(Collection<? extends InterfaceC1069b> collection);

    InterfaceC1069b E(InterfaceC1072e interfaceC1072e, B b10, AbstractC1083p abstractC1083p, a aVar);

    @Override // Ei.InterfaceC1068a, Ei.InterfaceC1078k
    InterfaceC1069b a();

    a getKind();

    @Override // Ei.InterfaceC1068a
    Collection<? extends InterfaceC1069b> k();
}
