package wk;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: wk.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC6718h extends I, ReadableByteChannel {
    InputStream K0();

    long T(InterfaceC6717g interfaceC6717g) throws IOException;

    C6716f g();

    byte[] h0() throws IOException;

    boolean s(long j10) throws IOException;

    String w0(Charset charset) throws IOException;

    int x0(x xVar) throws IOException;
}
