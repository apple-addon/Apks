package com.google.android.exoplayer2.source.hls.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class HlsDownloader extends com.google.android.exoplayer2.offline.SegmentDownloader<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> {
    public HlsDownloader(android.net.Uri r1, java.util.List<com.google.android.exoplayer2.offline.StreamKey> r2, com.google.android.exoplayer2.offline.DownloaderConstructorHelper r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    private void addMediaPlaylistDataSpecs(java.util.List<android.net.Uri> r2, java.util.List<com.google.android.exoplayer2.upstream.DataSpec> r3) {
            r1 = this;
            r1 = 0
        L1:
            int r0 = r2.size()
            if (r1 >= r0) goto L17
            java.lang.Object r0 = r2.get(r1)
            android.net.Uri r0 = (android.net.Uri) r0
            com.google.android.exoplayer2.upstream.DataSpec r0 = com.google.android.exoplayer2.offline.SegmentDownloader.getCompressibleDataSpec(r0)
            r3.add(r0)
            int r1 = r1 + 1
            goto L1
        L17:
            return
    }

    private void addSegment(com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r10, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment r11, java.util.HashSet<android.net.Uri> r12, java.util.ArrayList<com.google.android.exoplayer2.offline.SegmentDownloader.Segment> r13) {
            r9 = this;
            java.lang.String r9 = r10.baseUri
            long r0 = r10.startTimeUs
            long r2 = r11.relativeStartTimeUs
            long r0 = r0 + r2
            java.lang.String r10 = r11.fullSegmentEncryptionKeyUri
            if (r10 == 0) goto L21
            android.net.Uri r10 = com.google.android.exoplayer2.util.UriUtil.resolveToUri(r9, r10)
            boolean r12 = r12.add(r10)
            if (r12 == 0) goto L21
            com.google.android.exoplayer2.offline.SegmentDownloader$Segment r12 = new com.google.android.exoplayer2.offline.SegmentDownloader$Segment
            com.google.android.exoplayer2.upstream.DataSpec r10 = com.google.android.exoplayer2.offline.SegmentDownloader.getCompressibleDataSpec(r10)
            r12.<init>(r0, r10)
            r13.add(r12)
        L21:
            java.lang.String r10 = r11.url
            android.net.Uri r3 = com.google.android.exoplayer2.util.UriUtil.resolveToUri(r9, r10)
            com.google.android.exoplayer2.upstream.DataSpec r2 = new com.google.android.exoplayer2.upstream.DataSpec
            long r4 = r11.byterangeOffset
            long r6 = r11.byterangeLength
            r8 = 0
            r2.<init>(r3, r4, r6, r8)
            com.google.android.exoplayer2.offline.SegmentDownloader$Segment r9 = new com.google.android.exoplayer2.offline.SegmentDownloader$Segment
            r9.<init>(r0, r2)
            r13.add(r9)
            return
    }

    private static com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist loadManifest(com.google.android.exoplayer2.upstream.DataSource r2, com.google.android.exoplayer2.upstream.DataSpec r3) throws java.io.IOException {
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser r0 = new com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser
            r0.<init>()
            r1 = 4
            java.lang.Object r2 = com.google.android.exoplayer2.upstream.ParsingLoadable.load(r2, r0, r3, r1)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist r2 = (com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist) r2
            return r2
    }

    @Override // com.google.android.exoplayer2.offline.SegmentDownloader
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.offline.FilterableManifest getManifest(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.DataSpec r2) throws java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist r0 = r0.getManifest(r1, r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.offline.SegmentDownloader
    public com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist getManifest(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.DataSpec r2) throws java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist r0 = loadManifest(r1, r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.offline.SegmentDownloader
    public /* bridge */ /* synthetic */ java.util.List getSegments(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.offline.FilterableManifest r2, boolean r3) throws java.lang.InterruptedException, java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist r2 = (com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist) r2
            java.util.List r0 = r0.getSegments(r1, r2, r3)
            return r0
    }

    public java.util.List<com.google.android.exoplayer2.offline.SegmentDownloader.Segment> getSegments(com.google.android.exoplayer2.upstream.DataSource r9, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist r10, boolean r11) throws java.io.IOException {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = r10 instanceof com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist
            if (r1 == 0) goto L11
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r10 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist) r10
            java.util.List<android.net.Uri> r10 = r10.mediaPlaylistUrls
            r8.addMediaPlaylistDataSpecs(r10, r0)
            goto L1e
        L11:
            java.lang.String r10 = r10.baseUri
            android.net.Uri r10 = android.net.Uri.parse(r10)
            com.google.android.exoplayer2.upstream.DataSpec r10 = com.google.android.exoplayer2.offline.SegmentDownloader.getCompressibleDataSpec(r10)
            r0.add(r10)
        L1e:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L2c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L6d
            java.lang.Object r2 = r0.next()
            com.google.android.exoplayer2.upstream.DataSpec r2 = (com.google.android.exoplayer2.upstream.DataSpec) r2
            com.google.android.exoplayer2.offline.SegmentDownloader$Segment r3 = new com.google.android.exoplayer2.offline.SegmentDownloader$Segment
            r4 = 0
            r3.<init>(r4, r2)
            r10.add(r3)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist r2 = loadManifest(r9, r2)     // Catch: java.io.IOException -> L68
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r2 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist) r2     // Catch: java.io.IOException -> L68
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r3 = r2.segments
            r4 = 0
            r5 = 0
        L4c:
            int r6 = r3.size()
            if (r5 >= r6) goto L2c
            java.lang.Object r6 = r3.get(r5)
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r6 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment) r6
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r7 = r6.initializationSegment
            if (r7 == 0) goto L62
            if (r7 == r4) goto L62
            r8.addSegment(r2, r7, r1, r10)
            r4 = r7
        L62:
            r8.addSegment(r2, r6, r1, r10)
            int r5 = r5 + 1
            goto L4c
        L68:
            r2 = move-exception
            if (r11 == 0) goto L6c
            goto L2c
        L6c:
            throw r2
        L6d:
            return r10
    }
}
