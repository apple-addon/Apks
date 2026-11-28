package p626ej;

import java.io.IOException;

/* JADX INFO: renamed from: ej.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC18328p extends InterfaceC18329q {

    /* JADX INFO: renamed from: ej.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends Cloneable, InterfaceC18329q {
        InterfaceC18328p build();

        /* JADX INFO: renamed from: d0 */
        a mo10463d0(C18316d c18316d, C18318f c18318f) throws IOException;
    }

    /* JADX INFO: renamed from: a */
    void mo10459a(C18317e c18317e) throws IOException;

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();
}
