package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface p extends p109ej.q {

    /* JADX INFO: compiled from: MusicApp */
    public interface a extends java.lang.Cloneable, p109ej.q {
        p109ej.p build();

        ej.p.a d0(p109ej.d r1, p109ej.f r2) throws java.io.IOException;
    }

    void a(p109ej.e r1) throws java.io.IOException;

    int getSerializedSize();

    ej.p.a newBuilderForType();

    ej.p.a toBuilder();
}
