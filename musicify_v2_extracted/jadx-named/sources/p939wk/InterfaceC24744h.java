package p939wk;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: wk.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC24744h extends InterfaceC24734I, ReadableByteChannel {
    /* JADX INFO: renamed from: K0 */
    InputStream mo30729K0();

    /* JADX INFO: renamed from: T */
    long mo30730T(InterfaceC24743g interfaceC24743g) throws IOException;

    /* JADX INFO: renamed from: g */
    C24742f mo30734g();

    /* JADX INFO: renamed from: h0 */
    byte[] mo30736h0() throws IOException;

    /* JADX INFO: renamed from: s */
    boolean mo30746s(long j10) throws IOException;

    /* JADX INFO: renamed from: w0 */
    String mo30747w0(Charset charset) throws IOException;

    /* JADX INFO: renamed from: x0 */
    int mo30748x0(C24760x c24760x) throws IOException;
}
