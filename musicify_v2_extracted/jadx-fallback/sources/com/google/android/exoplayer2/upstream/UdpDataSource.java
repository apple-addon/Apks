package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class UdpDataSource extends com.google.android.exoplayer2.upstream.BaseDataSource {
    public static final int DEFAULT_MAX_PACKET_SIZE = 2000;
    public static final int DEFAULT_SOCKET_TIMEOUT_MILLIS = 8000;
    private java.net.InetAddress address;
    private java.net.MulticastSocket multicastSocket;
    private boolean opened;
    private final java.net.DatagramPacket packet;
    private final byte[] packetBuffer;
    private int packetRemaining;
    private java.net.DatagramSocket socket;
    private java.net.InetSocketAddress socketAddress;
    private final int socketTimeoutMillis;
    private android.net.Uri uri;

    /* JADX INFO: compiled from: MusicApp */
    public static final class UdpDataSourceException extends java.io.IOException {
        public UdpDataSourceException(java.io.IOException r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    public UdpDataSource() {
            r1 = this;
            r0 = 2000(0x7d0, float:2.803E-42)
            r1.<init>(r0)
            return
    }

    public UdpDataSource(int r2) {
            r1 = this;
            r0 = 8000(0x1f40, float:1.121E-41)
            r1.<init>(r2, r0)
            return
    }

    public UdpDataSource(int r3, int r4) {
            r2 = this;
            r0 = 1
            r2.<init>(r0)
            r2.socketTimeoutMillis = r4
            byte[] r4 = new byte[r3]
            r2.packetBuffer = r4
            java.net.DatagramPacket r0 = new java.net.DatagramPacket
            r1 = 0
            r0.<init>(r4, r1, r3)
            r2.packet = r0
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
            r3 = this;
            r0 = 0
            r3.uri = r0
            java.net.MulticastSocket r1 = r3.multicastSocket
            if (r1 == 0) goto Le
            java.net.InetAddress r2 = r3.address     // Catch: java.io.IOException -> Lc
            r1.leaveGroup(r2)     // Catch: java.io.IOException -> Lc
        Lc:
            r3.multicastSocket = r0
        Le:
            java.net.DatagramSocket r1 = r3.socket
            if (r1 == 0) goto L17
            r1.close()
            r3.socket = r0
        L17:
            r3.address = r0
            r3.socketAddress = r0
            r0 = 0
            r3.packetRemaining = r0
            boolean r1 = r3.opened
            if (r1 == 0) goto L27
            r3.opened = r0
            r3.transferEnded()
        L27:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r0 = this;
            android.net.Uri r0 = r0.uri
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            boolean r0 = r0.opened
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r4) throws com.google.android.exoplayer2.upstream.UdpDataSource.UdpDataSourceException {
            r3 = this;
            android.net.Uri r0 = r4.uri
            r3.uri = r0
            java.lang.String r0 = r0.getHost()
            android.net.Uri r1 = r3.uri
            int r1 = r1.getPort()
            r3.transferInitializing(r4)
            java.net.InetAddress r0 = java.net.InetAddress.getByName(r0)     // Catch: java.io.IOException -> L5b
            r3.address = r0     // Catch: java.io.IOException -> L5b
            java.net.InetSocketAddress r0 = new java.net.InetSocketAddress     // Catch: java.io.IOException -> L5b
            java.net.InetAddress r2 = r3.address     // Catch: java.io.IOException -> L5b
            r0.<init>(r2, r1)     // Catch: java.io.IOException -> L5b
            r3.socketAddress = r0     // Catch: java.io.IOException -> L5b
            java.net.InetAddress r0 = r3.address     // Catch: java.io.IOException -> L5b
            boolean r0 = r0.isMulticastAddress()     // Catch: java.io.IOException -> L5b
            if (r0 == 0) goto L3b
            java.net.MulticastSocket r0 = new java.net.MulticastSocket     // Catch: java.io.IOException -> L5b
            java.net.InetSocketAddress r1 = r3.socketAddress     // Catch: java.io.IOException -> L5b
            r0.<init>(r1)     // Catch: java.io.IOException -> L5b
            r3.multicastSocket = r0     // Catch: java.io.IOException -> L5b
            java.net.InetAddress r1 = r3.address     // Catch: java.io.IOException -> L5b
            r0.joinGroup(r1)     // Catch: java.io.IOException -> L5b
            java.net.MulticastSocket r0 = r3.multicastSocket     // Catch: java.io.IOException -> L5b
            r3.socket = r0     // Catch: java.io.IOException -> L5b
            goto L44
        L3b:
            java.net.DatagramSocket r0 = new java.net.DatagramSocket     // Catch: java.io.IOException -> L5b
            java.net.InetSocketAddress r1 = r3.socketAddress     // Catch: java.io.IOException -> L5b
            r0.<init>(r1)     // Catch: java.io.IOException -> L5b
            r3.socket = r0     // Catch: java.io.IOException -> L5b
        L44:
            java.net.DatagramSocket r0 = r3.socket     // Catch: java.net.SocketException -> L54
            int r1 = r3.socketTimeoutMillis     // Catch: java.net.SocketException -> L54
            r0.setSoTimeout(r1)     // Catch: java.net.SocketException -> L54
            r0 = 1
            r3.opened = r0
            r3.transferStarted(r4)
            r3 = -1
            return r3
        L54:
            r3 = move-exception
            com.google.android.exoplayer2.upstream.UdpDataSource$UdpDataSourceException r4 = new com.google.android.exoplayer2.upstream.UdpDataSource$UdpDataSourceException
            r4.<init>(r3)
            throw r4
        L5b:
            r3 = move-exception
            com.google.android.exoplayer2.upstream.UdpDataSource$UdpDataSourceException r4 = new com.google.android.exoplayer2.upstream.UdpDataSource$UdpDataSourceException
            r4.<init>(r3)
            throw r4
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r3, int r4, int r5) throws com.google.android.exoplayer2.upstream.UdpDataSource.UdpDataSourceException {
            r2 = this;
            if (r5 != 0) goto L4
            r2 = 0
            return r2
        L4:
            int r0 = r2.packetRemaining
            if (r0 != 0) goto L22
            java.net.DatagramSocket r0 = r2.socket     // Catch: java.io.IOException -> L1b
            java.net.DatagramPacket r1 = r2.packet     // Catch: java.io.IOException -> L1b
            r0.receive(r1)     // Catch: java.io.IOException -> L1b
            java.net.DatagramPacket r0 = r2.packet
            int r0 = r0.getLength()
            r2.packetRemaining = r0
            r2.bytesTransferred(r0)
            goto L22
        L1b:
            r2 = move-exception
            com.google.android.exoplayer2.upstream.UdpDataSource$UdpDataSourceException r3 = new com.google.android.exoplayer2.upstream.UdpDataSource$UdpDataSourceException
            r3.<init>(r2)
            throw r3
        L22:
            java.net.DatagramPacket r0 = r2.packet
            int r0 = r0.getLength()
            int r1 = r2.packetRemaining
            int r0 = r0 - r1
            int r5 = java.lang.Math.min(r1, r5)
            byte[] r1 = r2.packetBuffer
            java.lang.System.arraycopy(r1, r0, r3, r4, r5)
            int r3 = r2.packetRemaining
            int r3 = r3 - r5
            r2.packetRemaining = r3
            return r5
    }
}
