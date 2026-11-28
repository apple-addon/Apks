package F3;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D extends AbstractC1119b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f3713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DatagramPacket f3714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f3715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DatagramSocket f3716i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MulticastSocket f3717j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public InetAddress f3718k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3719m;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends k {
    }

    public D() {
        super(true);
        this.f3712e = 8000;
        byte[] bArr = new byte[2000];
        this.f3713f = bArr;
        this.f3714g = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // F3.f
    public final long b(n nVar) throws a {
        Uri uri = nVar.f3759a;
        this.f3715h = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f3715h.getPort();
        e(nVar);
        try {
            this.f3718k = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f3718k, port);
            if (this.f3718k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f3717j = multicastSocket;
                multicastSocket.joinGroup(this.f3718k);
                this.f3716i = this.f3717j;
            } else {
                this.f3716i = new DatagramSocket(inetSocketAddress);
            }
            this.f3716i.setSoTimeout(this.f3712e);
            this.l = true;
            f(nVar);
            return -1L;
        } catch (IOException e10) {
            throw new a(2001, e10);
        } catch (SecurityException e11) {
            throw new a(2006, e11);
        }
    }

    @Override // F3.f
    public final void close() {
        this.f3715h = null;
        MulticastSocket multicastSocket = this.f3717j;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f3718k;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.f3717j = null;
        }
        DatagramSocket datagramSocket = this.f3716i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f3716i = null;
        }
        this.f3718k = null;
        this.f3719m = 0;
        if (this.l) {
            this.l = false;
            d();
        }
    }

    @Override // F3.f
    public final Uri getUri() {
        return this.f3715h;
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f3719m;
        DatagramPacket datagramPacket = this.f3714g;
        if (i12 == 0) {
            try {
                DatagramSocket datagramSocket = this.f3716i;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f3719m = length;
                c(length);
            } catch (SocketTimeoutException e10) {
                throw new a(2002, e10);
            } catch (IOException e11) {
                throw new a(2001, e11);
            }
        }
        int length2 = datagramPacket.getLength();
        int i13 = this.f3719m;
        int iMin = Math.min(i13, i11);
        System.arraycopy(this.f3713f, length2 - i13, bArr, i10, iMin);
        this.f3719m -= iMin;
        return iMin;
    }
}
