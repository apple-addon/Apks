package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.OutputBuffer;
import java.lang.Exception;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class SimpleDecoder<I extends com.google.android.exoplayer2.decoder.DecoderInputBuffer, O extends com.google.android.exoplayer2.decoder.OutputBuffer, E extends java.lang.Exception> implements com.google.android.exoplayer2.decoder.Decoder<I, O, E> {
    private int availableInputBufferCount;
    private final I[] availableInputBuffers;
    private int availableOutputBufferCount;
    private final O[] availableOutputBuffers;
    private final java.lang.Thread decodeThread;
    private I dequeuedInputBuffer;
    private E exception;
    private boolean flushed;
    private final java.lang.Object lock;
    private final java.util.ArrayDeque<I> queuedInputBuffers;
    private final java.util.ArrayDeque<O> queuedOutputBuffers;
    private boolean released;
    private int skippedOutputBufferCount;


    public SimpleDecoder(I[] r4, O[] r5) {
            r3 = this;
            r3.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r3.lock = r0
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r3.queuedInputBuffers = r0
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r3.queuedOutputBuffers = r0
            r3.availableInputBuffers = r4
            int r4 = r4.length
            r3.availableInputBufferCount = r4
            r4 = 0
            r0 = r4
        L1f:
            int r1 = r3.availableInputBufferCount
            if (r0 >= r1) goto L2e
            I extends com.google.android.exoplayer2.decoder.DecoderInputBuffer[] r1 = r3.availableInputBuffers
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = r3.createInputBuffer()
            r1[r0] = r2
            int r0 = r0 + 1
            goto L1f
        L2e:
            r3.availableOutputBuffers = r5
            int r5 = r5.length
            r3.availableOutputBufferCount = r5
        L33:
            int r5 = r3.availableOutputBufferCount
            if (r4 >= r5) goto L42
            O extends com.google.android.exoplayer2.decoder.OutputBuffer[] r5 = r3.availableOutputBuffers
            com.google.android.exoplayer2.decoder.OutputBuffer r0 = r3.createOutputBuffer()
            r5[r4] = r0
            int r4 = r4 + 1
            goto L33
        L42:
            com.google.android.exoplayer2.decoder.SimpleDecoder$1 r4 = new com.google.android.exoplayer2.decoder.SimpleDecoder$1
            r4.<init>(r3)
            r3.decodeThread = r4
            r4.start()
            return
    }

    public static /* synthetic */ void access$000(com.google.android.exoplayer2.decoder.SimpleDecoder r0) {
            r0.run()
            return
    }

    private boolean canDecodeBuffer() {
            r1 = this;
            java.util.ArrayDeque<I extends com.google.android.exoplayer2.decoder.DecoderInputBuffer> r0 = r1.queuedInputBuffers
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Le
            int r1 = r1.availableOutputBufferCount
            if (r1 <= 0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    private boolean decode() throws java.lang.InterruptedException {
            r6 = this;
            java.lang.Object r0 = r6.lock
            monitor-enter(r0)
        L3:
            boolean r1 = r6.released     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L16
            boolean r1 = r6.canDecodeBuffer()     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L16
            java.lang.Object r1 = r6.lock     // Catch: java.lang.Throwable -> L13
            r1.wait()     // Catch: java.lang.Throwable -> L13
            goto L3
        L13:
            r6 = move-exception
            goto L9c
        L16:
            boolean r1 = r6.released     // Catch: java.lang.Throwable -> L13
            r2 = 0
            if (r1 == 0) goto L1d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            return r2
        L1d:
            java.util.ArrayDeque<I extends com.google.android.exoplayer2.decoder.DecoderInputBuffer> r1 = r6.queuedInputBuffers     // Catch: java.lang.Throwable -> L13
            java.lang.Object r1 = r1.removeFirst()     // Catch: java.lang.Throwable -> L13
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = (com.google.android.exoplayer2.decoder.DecoderInputBuffer) r1     // Catch: java.lang.Throwable -> L13
            O extends com.google.android.exoplayer2.decoder.OutputBuffer[] r3 = r6.availableOutputBuffers     // Catch: java.lang.Throwable -> L13
            int r4 = r6.availableOutputBufferCount     // Catch: java.lang.Throwable -> L13
            r5 = 1
            int r4 = r4 - r5
            r6.availableOutputBufferCount = r4     // Catch: java.lang.Throwable -> L13
            r3 = r3[r4]     // Catch: java.lang.Throwable -> L13
            boolean r4 = r6.flushed     // Catch: java.lang.Throwable -> L13
            r6.flushed = r2     // Catch: java.lang.Throwable -> L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            boolean r0 = r1.isEndOfStream()
            if (r0 == 0) goto L3f
            r0 = 4
            r3.addFlag(r0)
            goto L6e
        L3f:
            boolean r0 = r1.isDecodeOnly()
            if (r0 == 0) goto L4a
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3.addFlag(r0)
        L4a:
            java.lang.Exception r0 = r6.decode(r1, r3, r4)     // Catch: java.lang.OutOfMemoryError -> L51 java.lang.RuntimeException -> L53
            r6.exception = r0     // Catch: java.lang.OutOfMemoryError -> L51 java.lang.RuntimeException -> L53
            goto L62
        L51:
            r0 = move-exception
            goto L55
        L53:
            r0 = move-exception
            goto L5c
        L55:
            java.lang.Exception r0 = r6.createUnexpectedDecodeException(r0)
            r6.exception = r0
            goto L62
        L5c:
            java.lang.Exception r0 = r6.createUnexpectedDecodeException(r0)
            r6.exception = r0
        L62:
            E extends java.lang.Exception r0 = r6.exception
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r6.lock
            monitor-enter(r0)
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6b
            return r2
        L6b:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6b
            throw r6
        L6e:
            java.lang.Object r4 = r6.lock
            monitor-enter(r4)
            boolean r0 = r6.flushed     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L7b
            r3.release()     // Catch: java.lang.Throwable -> L79
            goto L95
        L79:
            r6 = move-exception
            goto L9a
        L7b:
            boolean r0 = r3.isDecodeOnly()     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L8a
            int r0 = r6.skippedOutputBufferCount     // Catch: java.lang.Throwable -> L79
            int r0 = r0 + r5
            r6.skippedOutputBufferCount = r0     // Catch: java.lang.Throwable -> L79
            r3.release()     // Catch: java.lang.Throwable -> L79
            goto L95
        L8a:
            int r0 = r6.skippedOutputBufferCount     // Catch: java.lang.Throwable -> L79
            r3.skippedOutputBufferCount = r0     // Catch: java.lang.Throwable -> L79
            r6.skippedOutputBufferCount = r2     // Catch: java.lang.Throwable -> L79
            java.util.ArrayDeque<O extends com.google.android.exoplayer2.decoder.OutputBuffer> r0 = r6.queuedOutputBuffers     // Catch: java.lang.Throwable -> L79
            r0.addLast(r3)     // Catch: java.lang.Throwable -> L79
        L95:
            r6.releaseInputBufferInternal(r1)     // Catch: java.lang.Throwable -> L79
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L79
            return r5
        L9a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L79
            throw r6
        L9c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r6
    }

    private void maybeNotifyDecodeLoop() {
            r1 = this;
            boolean r0 = r1.canDecodeBuffer()
            if (r0 == 0) goto Lb
            java.lang.Object r1 = r1.lock
            r1.notify()
        Lb:
            return
    }

    private void maybeThrowException() throws java.lang.Exception {
            r0 = this;
            E extends java.lang.Exception r0 = r0.exception
            if (r0 != 0) goto L5
            return
        L5:
            throw r0
    }

    private void releaseInputBufferInternal(I r4) {
            r3 = this;
            r4.clear()
            I extends com.google.android.exoplayer2.decoder.DecoderInputBuffer[] r0 = r3.availableInputBuffers
            int r1 = r3.availableInputBufferCount
            int r2 = r1 + 1
            r3.availableInputBufferCount = r2
            r0[r1] = r4
            return
    }

    private void releaseOutputBufferInternal(O r4) {
            r3 = this;
            r4.clear()
            O extends com.google.android.exoplayer2.decoder.OutputBuffer[] r0 = r3.availableOutputBuffers
            int r1 = r3.availableOutputBufferCount
            int r2 = r1 + 1
            r3.availableOutputBufferCount = r2
            r0[r1] = r4
            return
    }

    private void run() {
            r1 = this;
        L0:
            boolean r0 = r1.decode()     // Catch: java.lang.InterruptedException -> L8
            if (r0 == 0) goto L7
            goto L0
        L7:
            return
        L8:
            r1 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
    }

    public abstract I createInputBuffer();

    public abstract O createOutputBuffer();

    public abstract E createUnexpectedDecodeException(java.lang.Throwable r1);

    public abstract E decode(I r1, O r2, boolean r3);

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public final I dequeueInputBuffer() throws java.lang.Exception {
            r4 = this;
            java.lang.Object r0 = r4.lock
            monitor-enter(r0)
            r4.maybeThrowException()     // Catch: java.lang.Throwable -> L22
            I extends com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = r4.dequeuedInputBuffer     // Catch: java.lang.Throwable -> L22
            r2 = 1
            if (r1 != 0) goto Ld
            r1 = r2
            goto Le
        Ld:
            r1 = 0
        Le:
            com.google.android.exoplayer2.util.Assertions.checkState(r1)     // Catch: java.lang.Throwable -> L22
            int r1 = r4.availableInputBufferCount     // Catch: java.lang.Throwable -> L22
            if (r1 != 0) goto L17
            r1 = 0
            goto L1e
        L17:
            I extends com.google.android.exoplayer2.decoder.DecoderInputBuffer[] r3 = r4.availableInputBuffers     // Catch: java.lang.Throwable -> L22
            int r1 = r1 - r2
            r4.availableInputBufferCount = r1     // Catch: java.lang.Throwable -> L22
            r1 = r3[r1]     // Catch: java.lang.Throwable -> L22
        L1e:
            r4.dequeuedInputBuffer = r1     // Catch: java.lang.Throwable -> L22
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            return r1
        L22:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            throw r4
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ java.lang.Object dequeueInputBuffer() throws java.lang.Exception {
            r0 = this;
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r0.dequeueInputBuffer()
            return r0
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public final O dequeueOutputBuffer() throws java.lang.Exception {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            r2.maybeThrowException()     // Catch: java.lang.Throwable -> L11
            java.util.ArrayDeque<O extends com.google.android.exoplayer2.decoder.OutputBuffer> r1 = r2.queuedOutputBuffers     // Catch: java.lang.Throwable -> L11
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L13
            r2 = 0
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return r2
        L11:
            r2 = move-exception
            goto L1d
        L13:
            java.util.ArrayDeque<O extends com.google.android.exoplayer2.decoder.OutputBuffer> r2 = r2.queuedOutputBuffers     // Catch: java.lang.Throwable -> L11
            java.lang.Object r2 = r2.removeFirst()     // Catch: java.lang.Throwable -> L11
            com.google.android.exoplayer2.decoder.OutputBuffer r2 = (com.google.android.exoplayer2.decoder.OutputBuffer) r2     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return r2
        L1d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r2
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ java.lang.Object dequeueOutputBuffer() throws java.lang.Exception {
            r0 = this;
            com.google.android.exoplayer2.decoder.OutputBuffer r0 = r0.dequeueOutputBuffer()
            return r0
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public final void flush() {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            r1 = 1
            r2.flushed = r1     // Catch: java.lang.Throwable -> L14
            r1 = 0
            r2.skippedOutputBufferCount = r1     // Catch: java.lang.Throwable -> L14
            I extends com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = r2.dequeuedInputBuffer     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            r2.releaseInputBufferInternal(r1)     // Catch: java.lang.Throwable -> L14
            r1 = 0
            r2.dequeuedInputBuffer = r1     // Catch: java.lang.Throwable -> L14
            goto L16
        L14:
            r2 = move-exception
            goto L40
        L16:
            java.util.ArrayDeque<I extends com.google.android.exoplayer2.decoder.DecoderInputBuffer> r1 = r2.queuedInputBuffers     // Catch: java.lang.Throwable -> L14
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L2a
            java.util.ArrayDeque<I extends com.google.android.exoplayer2.decoder.DecoderInputBuffer> r1 = r2.queuedInputBuffers     // Catch: java.lang.Throwable -> L14
            java.lang.Object r1 = r1.removeFirst()     // Catch: java.lang.Throwable -> L14
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = (com.google.android.exoplayer2.decoder.DecoderInputBuffer) r1     // Catch: java.lang.Throwable -> L14
            r2.releaseInputBufferInternal(r1)     // Catch: java.lang.Throwable -> L14
            goto L16
        L2a:
            java.util.ArrayDeque<O extends com.google.android.exoplayer2.decoder.OutputBuffer> r1 = r2.queuedOutputBuffers     // Catch: java.lang.Throwable -> L14
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L3e
            java.util.ArrayDeque<O extends com.google.android.exoplayer2.decoder.OutputBuffer> r1 = r2.queuedOutputBuffers     // Catch: java.lang.Throwable -> L14
            java.lang.Object r1 = r1.removeFirst()     // Catch: java.lang.Throwable -> L14
            com.google.android.exoplayer2.decoder.OutputBuffer r1 = (com.google.android.exoplayer2.decoder.OutputBuffer) r1     // Catch: java.lang.Throwable -> L14
            r1.release()     // Catch: java.lang.Throwable -> L14
            goto L2a
        L3e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r2
    }

    public final void queueInputBuffer(I r3) throws java.lang.Exception {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            r2.maybeThrowException()     // Catch: java.lang.Throwable -> L1d
            I extends com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = r2.dequeuedInputBuffer     // Catch: java.lang.Throwable -> L1d
            if (r3 != r1) goto Lc
            r1 = 1
            goto Ld
        Lc:
            r1 = 0
        Ld:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r1)     // Catch: java.lang.Throwable -> L1d
            java.util.ArrayDeque<I extends com.google.android.exoplayer2.decoder.DecoderInputBuffer> r1 = r2.queuedInputBuffers     // Catch: java.lang.Throwable -> L1d
            r1.addLast(r3)     // Catch: java.lang.Throwable -> L1d
            r2.maybeNotifyDecodeLoop()     // Catch: java.lang.Throwable -> L1d
            r3 = 0
            r2.dequeuedInputBuffer = r3     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            return
        L1d:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            throw r2
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ void queueInputBuffer(java.lang.Object r1) throws java.lang.Exception {
            r0 = this;
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = (com.google.android.exoplayer2.decoder.DecoderInputBuffer) r1
            r0.queueInputBuffer(r1)
            return
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public void release() {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            r1 = 1
            r2.released = r1     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r1 = r2.lock     // Catch: java.lang.Throwable -> L1a
            r1.notify()     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            java.lang.Thread r2 = r2.decodeThread     // Catch: java.lang.InterruptedException -> L12
            r2.join()     // Catch: java.lang.InterruptedException -> L12
            return
        L12:
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r2.interrupt()
            return
        L1a:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            throw r2
    }

    public void releaseOutputBuffer(O r2) {
            r1 = this;
            java.lang.Object r0 = r1.lock
            monitor-enter(r0)
            r1.releaseOutputBufferInternal(r2)     // Catch: java.lang.Throwable -> Lb
            r1.maybeNotifyDecodeLoop()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return
        Lb:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r1
    }

    public final void setInitialInputBufferSize(int r4) {
            r3 = this;
            int r0 = r3.availableInputBufferCount
            I extends com.google.android.exoplayer2.decoder.DecoderInputBuffer[] r1 = r3.availableInputBuffers
            int r1 = r1.length
            r2 = 0
            if (r0 != r1) goto La
            r0 = 1
            goto Lb
        La:
            r0 = r2
        Lb:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            I extends com.google.android.exoplayer2.decoder.DecoderInputBuffer[] r3 = r3.availableInputBuffers
            int r0 = r3.length
        L11:
            if (r2 >= r0) goto L1b
            r1 = r3[r2]
            r1.ensureSpaceForWrite(r4)
            int r2 = r2 + 1
            goto L11
        L1b:
            return
    }
}
