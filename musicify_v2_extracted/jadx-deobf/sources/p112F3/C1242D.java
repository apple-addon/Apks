package p112F3;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: renamed from: F3.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1242D extends AbstractC1244b {

    /* JADX INFO: renamed from: e */
    public final int f3722e;

    /* JADX INFO: renamed from: f */
    public final byte[] f3723f;

    /* JADX INFO: renamed from: g */
    public final DatagramPacket f3724g;

    /* JADX INFO: renamed from: h */
    public Uri f3725h;

    /* JADX INFO: renamed from: i */
    public DatagramSocket f3726i;

    /* JADX INFO: renamed from: j */
    public MulticastSocket f3727j;

    /* JADX INFO: renamed from: k */
    public InetAddress f3728k;

    /* JADX INFO: renamed from: l */
    public boolean f3729l;

    /* JADX INFO: renamed from: m */
    public int f3730m;

    /* JADX INFO: renamed from: F3.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C1253k {
    }

    public C1242D() {
        super(true);
        this.f3722e = 8000;
        byte[] bArr = new byte[2000];
        this.f3723f = bArr;
        this.f3724g = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: b */
    public final long mo2166b(C1256n c1256n) throws a {
        Uri uri = c1256n.f3770a;
        this.f3725h = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f3725h.getPort();
        m2172e(c1256n);
        try {
            this.f3728k = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f3728k, port);
            if (this.f3728k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f3727j = multicastSocket;
                multicastSocket.joinGroup(this.f3728k);
                this.f3726i = this.f3727j;
            } else {
                this.f3726i = new DatagramSocket(inetSocketAddress);
            }
            this.f3726i.setSoTimeout(this.f3722e);
            this.f3729l = true;
            m2173f(c1256n);
            return -1L;
        } catch (IOException e10) {
            throw new a(2001, e10);
        } catch (SecurityException e11) {
            throw new a(2006, e11);
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final void close() {
        this.f3725h = null;
        MulticastSocket multicastSocket = this.f3727j;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f3728k;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.f3727j = null;
        }
        DatagramSocket datagramSocket = this.f3726i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f3726i = null;
        }
        this.f3728k = null;
        this.f3730m = 0;
        if (this.f3729l) {
            this.f3729l = false;
            m2171d();
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final Uri getUri() {
        return this.f3725h;
    }

    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f3730m;
        DatagramPacket datagramPacket = this.f3724g;
        if (i12 == 0) {
            try {
                DatagramSocket datagramSocket = this.f3726i;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f3730m = length;
                m2170c(length);
            } catch (SocketTimeoutException e10) {
                throw new a(2002, e10);
            } catch (IOException e11) {
                throw new a(2001, e11);
            }
        }
        int length2 = datagramPacket.getLength();
        int i13 = this.f3730m;
        int iMin = Math.min(i13, i11);
        System.arraycopy(this.f3723f, length2 - i13, bArr, i10, iMin);
        this.f3730m -= iMin;
        return iMin;
    }
}
