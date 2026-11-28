package p109ej;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface p extends q {

    /* JADX INFO: compiled from: MusicApp */
    public interface a extends Cloneable, q {
        p build();

        a d0(d dVar, f fVar) throws IOException;
    }

    void a(e eVar) throws IOException;

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();
}
